package com.onlineedu.builder;

import com.onlineedu.core.models.*;
import java.util.*;
import java.time.Duration;

public class CoursePackageBuilder {
    private String id = UUID.randomUUID().toString();
    private Course course;
    private final List<String> materials = new ArrayList<>();
    private Duration accessDuration = Duration.ofDays(30);

    public CoursePackageBuilder withId(String id) {
        this.id = id;
        return this;
    }

    public CoursePackageBuilder withCourse(Course course) {
        this.course = course;
        return this;
    }

    public CoursePackageBuilder addMaterial(String material) {
        this.materials.add(material);
        return this;
    }

    public CoursePackageBuilder withAccessDays(long days) {
        this.accessDuration = Duration.ofDays(days);
        return this;
    }

    public CoursePackage build() {
        if (course == null) throw new IllegalStateException("Course is required");
        return new CoursePackage(id, course, new ArrayList<>(materials), accessDuration);
    }
}