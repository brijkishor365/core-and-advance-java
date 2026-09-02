package com.qburst.java17;

public sealed class UpiPayment extends Payment permits PhonepayPayment, GooglePayPayment{
}
