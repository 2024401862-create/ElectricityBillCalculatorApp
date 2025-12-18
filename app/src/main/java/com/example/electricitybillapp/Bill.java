package com.example.electricitybillapp;

public class Bill {
    private int id;
    private String month;
    private double unit, total, rebate, finalCost;

    public Bill(int id, String month, double unit, double total, double rebate, double finalCost) {
        this.id = id;
        this.month = month;
        this.unit = unit;
        this.total = total;
        this.rebate = rebate;
        this.finalCost = finalCost;
    }

    public int getId() { return id; }
    public String getMonth() { return month; }
    public double getUnit() { return unit; }
    public double getTotal() { return total; }
    public double getRebate() { return rebate; }
    public double getFinalCost() { return finalCost; }
}
