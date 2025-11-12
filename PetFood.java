package com.codegnan.oopassignment;

import java.util.Scanner;

public class PetFood {
	// Private variables for encapsulation
    private int petID;
    private int quantity;

    // Constructor
    public PetFood(int petID, int quantity) {
        this.petID = petID;
        this.quantity = quantity;
    }

    // Getters
    public int getPetID() {
        return petID;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters
    public void setPetID(int petID) {
        this.petID = petID;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Method 1: computeCostByQuantity
    public int computeCostByQuantity(int q) {
        int cost = q * 2;
        return Math.min(cost, 1000); // Cap at 1000
    }

    // Method 2: computeFixedCost
    public int computeFixedCost() {
        return 15; // Always 15
    }

    // Method 3: computeQuantityPlusFixed
    public int computeQuantityPlusFixed(int q) {
        int cost = (q * 2) + 15;
        return Math.min(cost, 1000); // Cap at 1000
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int petID = sc.nextInt();
        int quantity = sc.nextInt();
        int quantity2 = sc.nextInt();
        int dummy = sc.nextInt(); // not used, just to match input format
        int quantity3 = sc.nextInt();

        // Create PetFood object
        PetFood pet = new PetFood(petID, quantity);

        // Output results
        System.out.println(pet.computeCostByQuantity(quantity2));
        System.out.println(pet.computeFixedCost());
        System.out.println(pet.computeQuantityPlusFixed(quantity3));
        System.out.println(pet.getPetID());
        System.out.println(pet.getQuantity());
    }

}
