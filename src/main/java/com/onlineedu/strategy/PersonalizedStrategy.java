package com.onlineedu.strategy;

import com.onlineedu.core.interfaces.IRecommendationStrategy;
import com.onlineedu.core.models.User;
import com.onlineedu.core.models.Course;
import java.util.*;

public class PersonalizedStrategy implements IRecommendationStrategy {

    @Override public List<Course> recommend(User user) {
        return new ArrayList<>();
    }
}