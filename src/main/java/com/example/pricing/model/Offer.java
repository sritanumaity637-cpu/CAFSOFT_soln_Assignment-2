package com.example.pricing.model;

public class Offer {

    private int start;
    private int end;
    private int price;

    public Offer(int start, int end, int price) {
        this.start = start;
        this.end = end;
        this.price = price;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }

    public int getPrice() {
        return price;
    }
}
