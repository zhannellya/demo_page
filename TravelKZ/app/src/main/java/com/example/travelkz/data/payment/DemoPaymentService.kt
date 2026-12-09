package com.example.travelkz.data.payment

import com.example.travelkz.domain.model.PaymentMethod
import kotlinx.coroutines.delay

data class PaymentResult(
    val success: Boolean,
    val transactionId: String,
    val message: String
)

class DemoPaymentService {
    suspend fun pay(amount: Int, method: PaymentMethod): PaymentResult {
        delay(1_400)
        val prefix = when (method) {
            PaymentMethod.KASPI -> "KSP"
            PaymentMethod.CARD -> "CRD"
            PaymentMethod.CASH -> "CSH"
        }
        return PaymentResult(
            success = true,
            transactionId = "$prefix-${System.currentTimeMillis()}",
            message = "OK $amount"
        )
    }
}
