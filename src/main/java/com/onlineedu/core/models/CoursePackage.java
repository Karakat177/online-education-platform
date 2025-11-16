package com.onlineedu.core.models;


import java.util.List;
import java.time.Duration;
import java.util.Collections;

public class CoursePackage {
    private final String id;
    private final Course course;
    private final List<String> materials;
    private final Duration accessDuration;

    public CoursePackage(String id, Course course, List<String> materials, Duration accessDuration) {
        this.id = id;
        this.course = course;
        this.materials = Collections.unmodifiableList(materials);
        this.accessDuration = accessDuration;
    }

    public String getId() { return id; }
    public Course getCourse() { return course; }
    public List<String> getMaterials() { return materials; }
    public Duration getAccessDuration() { return accessDuration; }

    @Override
    public String toString() {
        return String.format("CoursePackage[id=%s,course=%s,materials=%d,days=%d]",
                id, course.getTitle(), materials.size(), accessDuration.toDays());
    }
}
