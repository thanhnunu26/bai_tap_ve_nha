package com.example.paymentapp.payment

interface PaymentMethod {
    fun pay(amount: Double): String
}
