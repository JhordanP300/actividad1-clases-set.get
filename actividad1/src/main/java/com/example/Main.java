package com.example;

public class Main {
    public static void main(String[] args) {
        
        // creacion de objetos Producto1
        Product product1 = new Product();

        product1.setId("P001");
        product1.setName("Laptop");
        product1.setPrice(999.99);
        product1.setStock(10);

        System.out.println(product1);

        //modificacion de atributos del producto1
        product1.setPrice(100.00);
        product1.setStock(15);


        // impresion de los atributos del producto1 con get
        System.out.println("Producto 1: " + product1.getName() + ", Precio: " + product1.getPrice() + ", Stock: " + product1.getStock());


        // creacion de objetos Producto2
        Product product2 = new Product();

        product2.setId("P002");
        product2.setName("Smartphone");
        product2.setPrice(499.99);
        product2.setStock(20);

        System.out.println(product2);
    
        // modificacion de atributos del producto2
        product2.setPrice(450.00);
        product2.setStock(25);


        // impresion de los atributos del producto2 con get
        System.out.println("Producto 2: " + product2.getName() + ", Precio: " + product2.getPrice() + ", Stock: " + product2.getStock());


    }
}