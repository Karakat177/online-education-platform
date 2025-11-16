package com.onlineedu.catalog;

import com.onlineedu.core.interfaces.ICourseCatalog;
import com.onlineedu.core.interfaces.ICourse;
import com.onlineedu.core.models.Course;

import java.util.*;
import java.math.BigDecimal;

public class InMemoryCourseCatalog implements ICourseCatalog {

    private final Map<String, Course> store = new LinkedHashMap<>();

    public InMemoryCourseCatalog() {
        Course c1 = new Course("c1", "Intro to Java", "Learn Java basics", new BigDecimal("19.99"));
        Course c2 = new Course("c2", "Data Structures", "Algorithms & Data Structures", new BigDecimal("29.99"));
        Course c3 = new Course("c3", "Web Dev", "Full-stack web development", new BigDecimal("39.99"));

        store.put(c1.getId(), c1);
        store.put(c2.getId(), c2);
        store.put(c3.getId(), c3);
    }

    @Override
    public List<ICourse> listCourses() {

        return new ArrayList<>(store.values());
    }

    @Override
    public ICourse getCourseById(String id) {
        return store.get(id);
    }
}
