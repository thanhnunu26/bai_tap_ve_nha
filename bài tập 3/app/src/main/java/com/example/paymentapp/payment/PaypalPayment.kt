package com.example.paymentapp.payment

class PaypalPayment : PaymentMethod {
    override fun pay(amount: Double): String {
        return "Thanh toán $amount bằng PayPal"
    }
}
