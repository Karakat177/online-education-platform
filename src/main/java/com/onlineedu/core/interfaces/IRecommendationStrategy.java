package com.onlineedu.core.interfaces;

import com.onlineedu.core.models.User;
import com.onlineedu.core.models.Course;
import java.util.List;
public interface IRecommendationStrategy {
    List<Course> recommend(User user);
}