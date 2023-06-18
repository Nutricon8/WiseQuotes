package com.codespear.wisequotes;

public class Category {
    private final String id;
    private final String text;
    private final String color;

    public Category(String text, String color, String id) {
        this.text = text;
        this.color = color;
        this.id = id;
    }

    public String getText() {
        return text;
    }
    public String getColor(){return color;}
    public String getId(){return id;}
}
