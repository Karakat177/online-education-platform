package com.onlineedu.core.interfaces;
import com.onlineedu.core.models.CoursePackage;
import com.onlineedu.core.models.User;
import com.onlineedu.core.models.PaymentResult;
public interface IPaymentGateway {
    PaymentResult pay(User user, CoursePackage coursePackage);
}