package com.shop.products;

import com.shop.visitor.Visitor;
//producto concreto ropa
public class Clothing implements Product {
    private final String name;
    private final double price;

    public Clothing(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // un visitante opera sobre la prenda
    public void accept(Visitor visitor) { visitor.visit(this); }

    public String getName() { return name; }
    public String getCategory() { return "Ropa"; }
    public double getPrice() { return price; }
}
