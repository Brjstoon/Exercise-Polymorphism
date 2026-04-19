package org.example;

public class Bike implements Vehicle{


    private String brand;
    private int hours;
    private double rate = 10;

    public Bike() {
    }

    public Bike(String brand, int hours) {
        this.brand = brand;
        this.hours = hours;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }
    @Override
    public double calculateRentalCost() {
        return (rate * getHours());
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike Brand: " + getBrand());
        System.out.println("Hourly Rental Rate: $" + rate);
        System.out.println("Rent For " + getHours() + " Hours.");
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }
}
