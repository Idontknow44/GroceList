package com.example.grocelist;


public class GroceryList {
    private String id;
    private String title;
    private int num;
    private String extraDetails;
    private String store;

    public GroceryList(String title, int num, String extraDetails, String store) {
        this.title = title;
        this.num = num;
        this.extraDetails = extraDetails;
        this.store = store;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public int getNum() {
        return num;
    }

    public String getExtraDetails() {
        return extraDetails;
    }

    public String getStore() {
        return store;
    }

}
