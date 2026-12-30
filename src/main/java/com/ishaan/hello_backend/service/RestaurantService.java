package com.ishaan.hello_backend.service;

import com.ishaan.hello_backend.model.Restaurant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RestaurantService {

    private final List<Restaurant> restaurants = List.of(
            new Restaurant("Truffles", 4.5, "Bengaluru"),
            new Restaurant("Toit", 4.3, "Bengaluru"),
            new Restaurant("Karim's", 4.8, "Delhi")
    );

    public RestaurantService() {

        System.out.println("RestaurantService Object created by Spring");
    }

    public List<Restaurant> getAllRestaurants() {

        return restaurants;
    }

    public Restaurant getFeaturedRestaurant() {
        Restaurant best = restaurants.get(0);

        for(Restaurant restaurant : restaurants) {
            if(restaurant.getRating() > best.getRating()) {
                best = restaurant;
            }
        }
        return best;
    }

    public Restaurant getRestaurantByName(String name) {
        for (Restaurant restaurant : restaurants) {
            if(restaurant.getName().equalsIgnoreCase(name)) {
                return restaurant;
            }
        }
        return null;
    }

    public List<Restaurant> getRestaurantsByCity(String city) {
        List<Restaurant> result = new ArrayList<>();
        for(Restaurant restaurant : restaurants) {
            if(restaurant.getCity().equalsIgnoreCase(city)) {
                result.add(restaurant);
            }
        }
        return result;
    }
}
