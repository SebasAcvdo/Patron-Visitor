package com.shop.products;

import com.shop.visitor.Visitor;

public class Book implements Product {
    private final String name;
    private final double price;

    public Book(String name, double price) {
        this.name = name;
        this.price = price;
    }

    //Llama al visitante para que realice su operación sobre este libro.
    public void accept(Visitor visitor) { visitor.visit(this); }

    public String getName() { return name; }
    public String getCategory() { return "Libro"; }
    public double getPrice() { return price; }
}
