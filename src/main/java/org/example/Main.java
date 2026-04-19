package org.example;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        List<Vehicle> rentedVehicles = new ArrayList<>();


        int choice;


        while (true){
            System.out.println("Vehicle Rental System \n1.Rent a Car \n2.Rent a Bike \n3.Rent a Truck \n4.View Rented Vehicles \n5.Exit");
            System.out.println("Enter your choice: ");
            choice= sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Enter Car Model: ");
                    String model = sc.nextLine();
                    System.out.println("Enter Rental Days: ");
                    int day = sc.nextInt();

                    Vehicle car = new Car(model , day);
                    rentedVehicles.add(car);

                    break;
                case 2:
                    System.out.println("Enter Bike Brand: ");
                    String brand = sc.nextLine();
                    System.out.println("Enter Rental Hours: ");
                    int hour = sc.nextInt();

                    Vehicle bike = new Bike(brand , hour);
                    rentedVehicles.add(bike);

                    break;
                case 3:
                    System.out.println("Enter Truck Type: ");
                    String type = sc.nextLine();
                    System.out.println("Enter Rental Weeks: ");
                    int week = sc.nextInt();

                    Vehicle truck = new Truck(type , week);
                    rentedVehicles.add(truck);
                    break;
                case 4:
                    if (rentedVehicles.isEmpty()){
                        System.out.println("No Vehicles Rented Yet.");
                    }
                    for (Vehicle v : rentedVehicles){
                        v.displayDetails();
                        System.out.println();
                    }
                    System.out.println("\n");
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");


            }



        }







    }
}