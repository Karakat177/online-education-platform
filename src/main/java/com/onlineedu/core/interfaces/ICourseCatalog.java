package com.onlineedu.core.interfaces;

import java.util.List;

public interface ICourseCatalog {
    List<ICourse> listCourses();
    ICourse getCourseById(String id);
}
