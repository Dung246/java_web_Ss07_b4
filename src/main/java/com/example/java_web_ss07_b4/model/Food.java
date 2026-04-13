package com.example.java_web_ss07_b4.model;

public class Food {
    private int id;
    private String name;
    private double price;
    private String category;
    private String imagePath;

    public Food(int id, String name, double price, String category, String imagePath) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.imagePath = imagePath;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public String getCategory() {
        return category;
    }
    public String getImagePath() {
        return imagePath;
    }
}