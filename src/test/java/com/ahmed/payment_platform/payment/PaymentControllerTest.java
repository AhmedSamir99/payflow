package com.ahmed.payment_platform.payment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PaymentController.class)
@Import(GlobalExceptionHandler.class)
public class PaymentControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    private PaymentService paymentService;

    @Test
    void createPayment_validRequest_returnsCreatedPayment() throws Exception {
        // Arrange: controller will call the service; we control the return value
        when(paymentService.createPayment(any()))
                .thenReturn(new PaymentResponseBody(1L, PaymentStatus.CREATED));

        String requestBody = """
                {
                  "merchantId": 100,
                  "orderId": 5001,
                  "amount": 750.00,
                  "currency": "EGP"
                }
                """;

        // Act + Assert: hit the real HTTP layer (validation + JSON serialization)
        mockMvc.perform(post("/api/v1/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentId").value(1))
                .andExpect(jsonPath("$.status").value("CREATED"));
    }

    @Test
    void createPayment_notValidRequest_returnsValidationFailed() throws Exception{


        String requestBody = """
                {
                  "merchantId": 100,
                  "orderId": 5001,
                  "amount": 0,
                  "currency": "EGP"
                }
                """;
        mockMvc.perform(post("/api/v1/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.amount").exists());

        // Validation failed before business logic — service must not run
        verify(paymentService, never()).createPayment(any());
    }

    @Test
    void getPaymentStatus_exists_returnsCreatedStatus() throws Exception {
        when(paymentService.getPaymentStatus(1L))
                .thenReturn(new PaymentStatusResponseBody(
                        1L,
                        100L,
                        5001L,
                        new BigDecimal("750.00"),
                        "EGP",
                        PaymentStatus.CREATED
                ));

        mockMvc.perform(get("/api/v1/payments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentId").value(1))
                .andExpect(jsonPath("$.merchantId").value(100))
                .andExpect(jsonPath("$.orderId").value(5001))
                .andExpect(jsonPath("$.amount").value(750.00))
                .andExpect(jsonPath("$.currency").value("EGP"))
                .andExpect(jsonPath("$.status").value("CREATED"));
    }

    @Test
    void getPaymentStatus_doesNotExists_notFound() throws Exception {
        // Same behavior as the real service: missing payment → 404 exception
        when(paymentService.getPaymentStatus(999L))
                .thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found"));

        mockMvc.perform(get("/api/v1/payments/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Payment not found"));
    }


}
