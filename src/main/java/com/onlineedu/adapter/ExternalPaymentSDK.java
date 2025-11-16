package com.onlineedu.adapter;

public class ExternalPaymentSDK {
    public String doPay(String userIdentifier, String orderReference, double amount) {
        System.out.println("[ExternalPaymentSDK] doPay user="+userIdentifier+" amount="+amount);
        return "ext-tx-" + orderReference;
    }
}
