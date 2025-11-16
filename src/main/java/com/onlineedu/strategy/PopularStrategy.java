package com.onlineedu.strategy;

import com.onlineedu.core.interfaces.IRecommendationStrategy;
import com.onlineedu.core.models.User;
import com.onlineedu.core.models.Course;
import java.util.*;

public class PopularStrategy implements IRecommendationStrategy {
    private final List<Course> globalHot;
    public PopularStrategy(List<Course> globalHot) { this.globalHot = globalHot; }

    @Override
    public List<Course> recommend(User user) {
        return globalHot.size() > 5 ? globalHot.subList(0,5) : new ArrayList<>(globalHot);
    }
}