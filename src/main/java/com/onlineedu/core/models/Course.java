package com.onlineedu.core.models;

import com.onlineedu.core.interfaces.ICourse;
import java.math.BigDecimal;

public class Course implements ICourse {
    private final String id;
    private final String title;
    private final String description;
    private final BigDecimal price;

    public Course(String id, String title, String description, BigDecimal price) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
    }

    public String getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("Course[id=%s,title=%s,price=%s]", id, title, price.toPlainString());
    }
}