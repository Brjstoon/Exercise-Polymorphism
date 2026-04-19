package org.example;

public class Car implements Vehicle{

    private String model;
    private int days;
    private double rate = 50;

    public Car() {
    }

    public Car(String model, int days) {
        this.model = model;
        this.days = days;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    @Override
    public double calculateRentalCost() {
        return (rate * getDays());
    }

    @Override
    public void displayDetails() {
        System.out.println("Car Model: " + getModel());
        System.out.println("Daily Rental Rate: $" + rate);
        System.out.println("Rent For " + getDays() + " Days.");
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }
}
