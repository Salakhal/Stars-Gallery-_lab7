package com.example.starsgallery_lab7.beans; // <-- Le bon package est ici !

public class Star {
    private int id;
    private String name;
    private String img;
    private float rating;
    private static int counter = 0;

    public Star(String name, String img, float rating) {
        this.id = ++counter;
        this.name = name;
        this.img = img;
        this.rating = rating;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getImg() { return img; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public float getStar() { return rating; }
    public void setStar(float rating) { this.rating = rating; }

    public void setName(String name) { this.name = name; }
    public void setImg(String img) { this.img = img; }
}