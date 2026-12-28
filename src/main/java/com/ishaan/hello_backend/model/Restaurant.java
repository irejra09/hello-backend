package com.ishaan.hello_backend.model;

public class Restaurant {
    private String name;
    private double rating;
    private String city;

    public Restaurant(String name, double rating, String city) {
        this.name = name;
        this.rating = rating;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public double getRating() {
        return rating;
    }

    public String getCity() {
        return city;
    }
}
