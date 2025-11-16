package com.onlineedu.core.models;

public class Material {
    private final String name;
    private final String url;

    public Material(String name, String url) {
        this.name = name;
        this.url = url;
    }

    public String getName() { return name; }
    public String getUrl() { return url; }
}