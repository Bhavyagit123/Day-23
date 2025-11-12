package com.codegnan.oopassignment;

import java.util.Scanner;

public class Donation {
	// Private variables for encapsulation
    private int donorID;
    private int donationAmount;

    // Constructor
    public Donation(int donorID, int donationAmount) {
        this.donorID = donorID;
        this.donationAmount = donationAmount;
    }

    // Getters
    public int getDonorID() {
        return donorID;
    }

    public int getDonationAmount() {
        return donationAmount;
    }

    // Setters
    public void setDonorID(int donorID) {
        this.donorID = donorID;
    }

    public void setDonationAmount(int donationAmount) {
        this.donationAmount = donationAmount;
    }

    // Method 1: Match based on amount × 2
    public int matchByAmount(int amount) {
        int match = amount * 2;
        return Math.min(match, 10000); // Cap at 10000
    }

    // Method 2: Fixed match of 50
    public int fixedMatch() {
        return 50;
    }

    // Method 3: Match based on amount × 2 + 50
    public int matchAmountPlusFixed(int amount) {
        int match = (amount * 2) + 50;
        return Math.min(match, 10000); // Cap at 10000
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int donorID = sc.nextInt();
        int donationAmount = sc.nextInt();
        int amount2 = sc.nextInt();
        int dummy = sc.nextInt(); // not used
        int amount3 = sc.nextInt();

        // Create object
        Donation d = new Donation(donorID, donationAmount);

        // Output results
        System.out.println(d.matchByAmount(amount2));
        System.out.println(d.fixedMatch());
        System.out.println(d.matchAmountPlusFixed(amount3));
        System.out.println(d.getDonorID());
        System.out.println(d.getDonationAmount());
    }

}
