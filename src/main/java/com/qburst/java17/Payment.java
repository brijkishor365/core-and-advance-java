package com.qburst.java17;

public sealed class Payment permits CreditCardPayment, UpiPayment, CashPayment{
}
