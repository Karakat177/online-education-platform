package com.onlineedu.factory;

import com.onlineedu.core.models.Course;
import java.math.BigDecimal;

public class BootcampCourseFactory implements AbstractCourseFactory {
    @Override
    public Course createCourse(String id, String title, String description, BigDecimal price) {
        return new Course(id, title + " [Bootcamp]", description +
                "\nIntensive format", price);
    }
}