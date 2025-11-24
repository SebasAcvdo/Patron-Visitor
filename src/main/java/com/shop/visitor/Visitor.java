package com.shop.visitor;

import com.shop.products.Book;
import com.shop.products.Clothing;
import com.shop.products.Electronics;

public interface Visitor {
    void visit(Book book);
    void visit(Clothing clothing);
    void visit(Electronics electronics);
}
