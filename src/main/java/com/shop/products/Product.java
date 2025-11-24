package com.shop.products;

import com.shop.visitor.Visitor;
// producto generico del sistema
public interface Product {

    
    void accept(Visitor visitor);

    String getName();

    String getCategory();

    // precio del producto
    double getPrice();
}
