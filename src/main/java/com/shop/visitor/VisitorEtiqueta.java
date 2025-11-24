package com.shop.visitor;

import com.shop.products.Book;
import com.shop.products.Clothing;
import com.shop.products.Electronics;


public class VisitorEtiqueta implements Visitor {
    public void visit(Book book) {
        System.out.println("[Etiqueta] " + book.getName() + " | " + book.getCategory() + " | $" + String.format("%.2f", book.getPrice()));
    }

    public void visit(Clothing clothing) {
        System.out.println("[Etiqueta] " + clothing.getName() + " | " + clothing.getCategory() + " | $" + String.format("%.2f", clothing.getPrice()));
    }

    public void visit(Electronics electronics) {
        System.out.println("[Etiqueta] " + electronics.getName() + " | " + electronics.getCategory() + " | $" + String.format("%.2f", electronics.getPrice()));
    }
}
