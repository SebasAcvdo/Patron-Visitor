package com.shop.visitor;

import com.shop.products.Book;
import com.shop.products.Clothing;
import com.shop.products.Electronics;


public class VisitorDescuento implements Visitor {
    public void visit(Book book) {
        double discounted = book.getPrice() * 0.90; // 10% descuento
        System.out.println(book.getName() + " - Precio con descuento: " + String.format("%.2f", discounted));
    }

    public void visit(Clothing clothing) {
        double discounted = clothing.getPrice() * 0.80; // 20% descuento
        System.out.println(clothing.getName() + " - Precio con descuento: " + String.format("%.2f", discounted));
    }

    public void visit(Electronics electronics) {
        double discounted = electronics.getPrice() * 0.85; // 15% descuento
        System.out.println(electronics.getName() + " - Precio con descuento: " + String.format("%.2f", discounted));
    }
}
