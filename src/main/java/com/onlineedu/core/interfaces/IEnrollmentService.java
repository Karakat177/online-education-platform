package com.onlineedu.core.interfaces;


import com.onlineedu.core.models.User;
import com.onlineedu.core.models.CoursePackage;
import com.onlineedu.core.models.PaymentResult;


public interface IEnrollmentService {
    PaymentResult enroll(User user, CoursePackage coursePackage);
}