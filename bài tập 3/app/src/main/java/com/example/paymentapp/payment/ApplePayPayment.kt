package com.example.paymentapp.payment

class ApplePayPayment : PaymentMethod {
    override fun pay(amount: Double): String {
        return "Thanh toán $amount bằng Apple Pay"
    }
}
