package com.onlineedu.factory;

import com.onlineedu.core.models.Course;
import java.math.BigDecimal;

public interface AbstractCourseFactory {
    Course createCourse(String id, String title, String description, BigDecimal price);
}