package com.example.java_web_ss07_b4.service;
import com.example.java_web_ss07_b4.model.Food;
import java.util.ArrayList;
import java.util.List;
public class FoodService {
    private static List<Food> foods = new ArrayList<>();
    private static int idCounter = 1;
    public static Food add(Food food) {
        foods.add(food);
        return food;
    }
    public static int nextId() {
        return idCounter++;
    }
    public static Food findById(int id) {
        return foods.stream()
                .filter(f -> f.getId() == id)
                .findFirst()
                .orElse(null);
    }
}