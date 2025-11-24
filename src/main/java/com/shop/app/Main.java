package com.shop.app;

import com.shop.products.Book;
import com.shop.products.Clothing;
import com.shop.products.Electronics;
import com.shop.products.Product;
import com.shop.visitor.Visitor;
import com.shop.visitor.VisitorDescuento;
import com.shop.visitor.VisitorEtiqueta;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Lista de productos 
        List<Product> products = Arrays.asList(
            new Book("Clean Code", 30.00),
            new Clothing("Jeans", 50.00),
            new Electronics("Smartphone", 299.99)
        );

        // Instancias de visitantes para comportamiento externo
        Visitor etiqueta = new VisitorEtiqueta();
        Visitor descuento = new VisitorDescuento();

        for (Product p : products) {
            p.accept(etiqueta);   // generar y mostrar etiqueta
            p.accept(descuento);  // calcular y mostrar precio con descuento
            System.out.println("---");
        }
    }
}
