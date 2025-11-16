package com.onlineedu.adapter;

import com.onlineedu.core.interfaces.IPaymentGateway;
import com.onlineedu.core.models.CoursePackage;
import com.onlineedu.core.models.PaymentResult;
import com.onlineedu.core.models.User;

public class PaymentAdapter implements IPaymentGateway {
    private final ExternalPaymentSDK sdk;

    public PaymentAdapter(ExternalPaymentSDK sdk) {
        this.sdk = sdk;
    }

    @Override
    public PaymentResult pay(User user, CoursePackage coursePackage) {
        String txId = sdk.doPay(user.getId(), coursePackage.getId(), coursePackage.getCourse().getPrice().doubleValue());
        return new PaymentResult(true, txId, "Paid via ExternalPaymentSDK");
    }
}