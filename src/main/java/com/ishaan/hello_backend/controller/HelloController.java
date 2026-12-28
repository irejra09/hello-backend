package com.ishaan.hello_backend.controller;

import com.ishaan.hello_backend.model.Cafe;
import com.ishaan.hello_backend.model.Restaurant;
import com.ishaan.hello_backend.service.RestaurantService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HelloController {

    private final RestaurantService restaurantService;

    public HelloController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from my first Spring Boot backend!";
    }

    @GetMapping("/bye")
    public String sayBye() {
        return "Goodbye! See you in the next class.";
    }

    @GetMapping("/restaurants")
    public List<Restaurant> getRestaurants() {
        return restaurantService.getAllRestaurants();
    }

    @GetMapping("/restaurants/featured")
    public Restaurant getFeaturedRestaurant() {
        return restaurantService.getFeaturedRestaurant();
    }

    @GetMapping("/cafes")
    public List<Cafe> getCafes() {
        return List.of(
             new Cafe("Hole in the wall", "Bengaluru", 340),
             new Cafe("Vihah", "Bengaluru", 320),
             new Cafe("Lopez", "Bengaluru", 380)
        );
    }

}