package com.onlineedu.facade;

import com.onlineedu.core.interfaces.*;
import com.onlineedu.core.models.*;
import com.onlineedu.builder.CoursePackageBuilder;
import com.onlineedu.adapter.*;
import com.onlineedu.observer.*;
import com.onlineedu.factory.*;
import com.onlineedu.strategy.*;
import java.util.*;

public class EducationPlatformFacade implements IEnrollmentService {
    private final ICourseCatalog catalog;
    private final IPaymentGateway paymentGateway;
    private final CoursePublisher publisher;
    private IRecommendationStrategy recommendationStrategy;
    public EducationPlatformFacade(ICourseCatalog catalog) {

        this.catalog = catalog;
        this.paymentGateway = new PaymentAdapter(new ExternalPaymentSDK());
        this.publisher = new CoursePublisher();
        this.recommendationStrategy = new PopularStrategy(new ArrayList<>());
    }
    public void registerSubscriber(INotificationSubscriber s) { publisher.subscribe(s); }
    public void unregisterSubscriber(INotificationSubscriber s) { publisher.unsubscribe(s); }

    public List<ICourse> browseCourses() { return catalog.listCourses(); }

    public CoursePackage createPackageFromCourseId(String courseId, List<String> materials, long days) {

        Course c = (Course)catalog.getCourseById(courseId);
        if(c==null) throw new IllegalArgumentException("Course not found: " + courseId);
        CoursePackage cp = new CoursePackageBuilder().withCourse(c).withAccessDays(days).build();
        publisher.publish(new NotificationEvent(NotificationEvent.Type.COURSE_PUBLISHED, cp.getId()));
        return cp;
    }
    @Override
    public PaymentResult enroll(User user, CoursePackage coursePackage) {
        PaymentResult res = paymentGateway.pay(user, coursePackage);
        if(res!=null && res.isSuccess()) {
            publisher.publish(new NotificationEvent(NotificationEvent.Type.PAYMENT_SUCCESS, coursePackage.getId()));
            publisher.publish(new NotificationEvent(NotificationEvent.Type.ENROLLED, user.getId()));
        }
        return res;
    }
    public List<Course> getRecommendations(User user) { return recommendationStrategy.recommend(user); }
    public void setRecommendationStrategy(IRecommendationStrategy s) { this.recommendationStrategy = s; }
}