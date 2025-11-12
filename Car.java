package com.codegnan.oopassignment;

import java.util.Scanner;

public class Car {
	// 🔒 Private variables (Encapsulation)
    private String model;
    private int year;

    // Setter for model
    public void setModel(String model) {
        this.model = model;
    }

    // Setter for year
    public void setYear(int year) {
        this.year = year;
    }

    // Getter for model
    public String getModel() {
        return model;
    }

    // Getter for year
    public int getYear() {
        return year;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        String model = sc.nextLine();
        int year = sc.nextInt();

        // Create Car object
        Car car = new Car();

        // Set attributes
        car.setModel(model);
        car.setYear(year);

        // Output using getters
        System.out.println("Model: " + car.getModel());
        System.out.println("Year: " + car.getYear());
    }

}
