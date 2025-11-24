package com.shop.products;

import com.shop.visitor.Visitor;
// producto concreto electronica

public class Electronics implements Product {
    private final String name;
    private final double price;

    public Electronics(String name, double price) {
        this.name = name;
        this.price = price;
    }

    //visitante opera sobre el producto 
    public void accept(Visitor visitor) { visitor.visit(this); }

    public String getName() { return name; }
    public String getCategory() { return "Electronica"; }
    public double getPrice() { return price; }
}
