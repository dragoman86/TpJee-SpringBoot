package tn.iteam.model;

import java.io.Serializable;

public class Product implements Serializable {
    private String refProd;
    private String designation;
    private double price;
    private int quantity;

    public Product() {
    }

    public Product(String refProd, String designation, double price, int quantity) {
        this.refProd = refProd;
        this.designation = designation;
        this.price = price;
        this.quantity = quantity;
    }

    public String getRefProd() {
        return refProd;
    }

    public void setRefProd(String refProd) {
        this.refProd = refProd;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Product{" +
                "refProd='" + refProd + '\'' +
                ", designation='" + designation + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
}
