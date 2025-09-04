package com.codingfatehpur.coffeeapp;

public class CoffeeModel {
    String Product_name,Product_sub,Product_Des,Product_price;
    int Product_image;

    public CoffeeModel(String product_name, String product_sub, String product_Des, String product_price, int product_image) {
        Product_name = product_name;
        Product_sub = product_sub;
        Product_Des = product_Des;
        Product_price = product_price;
        Product_image = product_image;
    }

    public String getProduct_name() {
        return Product_name;
    }

    public void setProduct_name(String product_name) {
        Product_name = product_name;
    }

    public String getProduct_sub() {
        return Product_sub;
    }

    public void setProduct_sub(String product_sub) {
        Product_sub = product_sub;
    }

    public String getProduct_Des() {
        return Product_Des;
    }

    public void setProduct_Des(String product_Des) {
        Product_Des = product_Des;
    }

    public String getProduct_price() {
        return Product_price;
    }

    public void setProduct_price(String product_price) {
        Product_price = product_price;
    }

    public int getProduct_image() {
        return Product_image;
    }

    public void setProduct_image(int product_image) {
        Product_image = product_image;
    }
}
