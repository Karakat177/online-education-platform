package com.onlineedu.app;

import com.onlineedu.catalog.InMemoryCourseCatalog;
import com.onlineedu.core.models.*;
import com.onlineedu.facade.EducationPlatformFacade;
import com.onlineedu.observer.*;
import com.onlineedu.strategy.*;
import com.onlineedu.factory.*;
import com.onlineedu.builder.CoursePackageBuilder;
import com.onlineedu.adapter.ExternalVideoSDK;
import com.onlineedu.adapter.VideoServiceAdapter;

import java.util.*;

public class MainDemo {

    public static void main(String[] args) {
        // ----------------- Setup Catalog -----------------
        InMemoryCourseCatalog catalog = new InMemoryCourseCatalog();

        // ----------------- Setup Facade -----------------
        EducationPlatformFacade facade = new EducationPlatformFacade(catalog);

        // ----------------- Observer Pattern -----------------
        EmailSubscriber emailSub = new EmailSubscriber("student@example.com");
        SMSSubscriber smsSub = new SMSSubscriber("+77001234567");
        InAppSubscriber inAppSub = new InAppSubscriber("user1");
        facade.registerSubscriber(emailSub);
        facade.registerSubscriber(smsSub);
        facade.registerSubscriber(inAppSub);

        // ----------------- Factory Pattern -----------------
        AbstractCourseFactory uniFactory = new UniversityCourseFactory();
        AbstractCourseFactory bootcampFactory = new BootcampCourseFactory();
        Course uniCourse = uniFactory.createCourse("u101", "Advanced Java", "Deep dive into Java", new java.math.BigDecimal("49.99"));
        Course bootcampCourse = bootcampFactory.createCourse("b201", "Fullstack Bootcamp", "Intensive web dev course", new java.math.BigDecimal("99.99"));

        // Добавляем созданные курсы в каталог (для demo)
        System.out.println("Catalog Courses:");
        catalog.listCourses().forEach(c -> System.out.println("- " + c.getTitle() + " : $" + c.getPrice()));

        // ----------------- Builder Pattern -----------------
        CoursePackage cp1 = new CoursePackageBuilder()
                .withCourse(uniCourse)
                .addMaterial("Lecture PDF")
                .addMaterial("Homework Exercises")
                .withAccessDays(60)
                .build();

        CoursePackage cp2 = new CoursePackageBuilder()
                .withCourse(bootcampCourse)
                .addMaterial("Video Lectures")
                .addMaterial("Project Files")
                .withAccessDays(90)
                .build();

        // ----------------- Strategy Pattern -----------------
        List<Course> popularCourses = Arrays.asList(uniCourse, bootcampCourse);
        facade.setRecommendationStrategy(new PopularStrategy(popularCourses));

        User user = new User("user1", "Alice");

        System.out.println("\nRecommended Courses for " + user.getName() + ":");
        facade.getRecommendations(user).forEach(c -> System.out.println("- " + c.getTitle()));

        // ----------------- Adapter Pattern -----------------
        ExternalVideoSDK videoSDK = new ExternalVideoSDK();
        VideoServiceAdapter videoService = new VideoServiceAdapter(videoSDK);
        System.out.println("\nPlaying course video for " + cp1.getCourse().getTitle());
        videoService.play("video123");
        System.out.println("Video status: " + videoService.getStatus("video123"));

        // ----------------- Facade + Observer -----------------
        System.out.println("\nEnrolling user into course package...");
        facade.enroll(user, cp1); // payment + notifications

        System.out.println("\nEnrolling user into bootcamp package...");
        facade.enroll(user, cp2); // payment + notifications
    }
}
