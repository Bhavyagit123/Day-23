package com.codegnan.oopassignment;

import java.util.Scanner;

public class Shipment {
	// Private variables for encapsulation
    private int shipmentID;
    private int[] weights;

    // Constructor
    public Shipment(int shipmentID, int[] weights) {
        this.shipmentID = shipmentID;
        this.weights = weights;
    }

    // Getters
    public int getShipmentID() {
        return shipmentID;
    }

    public int getTotalWeight() {
        int sum = 0;
        for (int w : weights) {
            sum += w;
        }
        return Math.min(sum, 5000); // Cap total at 5000
    }

    // Setters
    public void setShipmentID(int shipmentID) {
        this.shipmentID = shipmentID;
    }

    public void setWeights(int[] weights) {
        this.weights = weights;
    }

    // Method 1: Compute total weight of given array
    public int totalWeight(int[] arr) {
        int sum = 0;
        for (int w : arr) {
            sum += w;
        }
        return Math.min(sum, 5000); // Cap at 5000
    }

    // Method 2: Compute adjusted single weight (×1.05)
    public int adjustedWeight(int weight) {
        int adjusted = (int) (weight * 1.05);
        return Math.min(adjusted, 5000); // Cap at 5000
    }

    // Method 3: Compute total + 50 fixed cost
    public int totalWithFixed(int[] arr) {
        int sum = 0;
        for (int w : arr) {
            sum += w;
        }
        sum += 50;
        return Math.min(sum, 5000); // Cap at 5000
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input shipment ID
        int id = sc.nextInt();

        // Input for setter weights
        int n = sc.nextInt();
        int[] weights = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
        }

        // Create Shipment object
        Shipment shipment = new Shipment(id, weights);

        // Input for method 1
        int n2 = sc.nextInt();
        int[] arr1 = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr1[i] = sc.nextInt();
        }

        // Input for method 2
        int singleWeight = sc.nextInt();

        // Input for method 3
        int n3 = sc.nextInt();
        int[] arr3 = new int[n3];
        for (int i = 0; i < n3; i++) {
            arr3[i] = sc.nextInt();
        }

        // Output results
        System.out.println(shipment.totalWeight(arr1));
        System.out.println(shipment.adjustedWeight(singleWeight));
        System.out.println(shipment.totalWithFixed(arr3));
        System.out.println(shipment.getShipmentID());
        System.out.println(shipment.getTotalWeight());
    }

}
