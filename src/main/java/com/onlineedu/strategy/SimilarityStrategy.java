package com.onlineedu.strategy;

import com.onlineedu.core.interfaces.IRecommendationStrategy;
import com.onlineedu.core.models.User;
import com.onlineedu.core.models.Course;
import java.util.*;

public class SimilarityStrategy implements IRecommendationStrategy {
    private final List<Course> all;
    public SimilarityStrategy(List<Course> all) { this.all = all; }

    @Override
    public List<Course> recommend(User user) {

        int shift = Math.abs(user.getId().hashCode()) % (all.size() == 0 ? 1 : all.size());
        List<Course> res = new ArrayList<>();
        for (int i = 0; i < all.size(); i++) res.add(all.get((i + shift) % all.size()));
        return res.subList(0, Math.min(5, res.size()));
    }
}