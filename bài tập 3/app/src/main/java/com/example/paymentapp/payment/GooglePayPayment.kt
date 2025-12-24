package com.example.paymentapp.payment

class GooglePayPayment : PaymentMethod {
    override fun pay(amount: Double): String {
        return "Thanh toán $amount bằng Google Pay"
    }
}
