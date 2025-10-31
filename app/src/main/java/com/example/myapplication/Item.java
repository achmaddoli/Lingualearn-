package com.example.myapplication;

public class Item {

    private String itemName;
    private int itemImageResource;

    public Item(String itemName, int itemImageResource) {
        this.itemName = itemName;
        this.itemImageResource = itemImageResource;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getItemImageResource() {
        return itemImageResource;
    }

    public void setItemImageResource(int itemImageResource) {
        this.itemImageResource = itemImageResource;
    }
}
