package com.onlineedu.core.models;

import java.time.Instant;

public class Enrollment {
    private final String id;
    private final User user;
    private final CoursePackage coursePackage;
    private final Instant enrolledAt;

    public Enrollment(String id, User user, CoursePackage coursePackage) {
        this.id = id;
        this.user = user;
        this.coursePackage = coursePackage;
        this.enrolledAt = Instant.now();
    }

    public String getId() { return id; }
    public User getUser() { return user; }
    public CoursePackage getCoursePackage() { return coursePackage; }
    public Instant getEnrolledAt() { return enrolledAt; }
}