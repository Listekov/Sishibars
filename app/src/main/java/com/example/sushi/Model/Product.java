package com.example.sushi.Model;


import java.util.Map;

public class Product {
    public int id;
    public String title;
    public String image;
    public int price;
    public int quantity = 1;
    public String description;

    public String category;

    public String fullDescription;

    public Map<String, Double> nutritionPer100g;

}

