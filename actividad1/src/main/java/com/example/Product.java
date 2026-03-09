package com.example;

public class Product {

    // atributos
    private String Id;
    private String Name;
    private double Price;
    private int Stock;


    // metodos getters y setters
    public String getId() {
        return Id;
    }
    public void setId(String Id) {
        this.Id = Id;
    }
    public String getName() {
        return Name;
    }
    public void setName(String Name) {
        this.Name = Name;
    }
    public double getPrice() {
        return Price;
    }
    public void setPrice(double Price) {
        if (Price < 0) {
            System.out.println("El precio no puede ser negativo");
        } else {
            this.Price = Price;
        }
    }
    public int getStock() {
        return Stock;
    }
    public void setStock(int stock) {
        if (stock < 0) {
            System.out.println("El stock no puede ser negativo");
        } else {
            this.Stock = stock;
        }
    }

    // metodo toString
    @Override
    public String toString() {
        return "Product [Id=" + Id + ", Name=" + Name + ", Price=" + Price + ", Stock=" + Stock + "]";
    }


}
