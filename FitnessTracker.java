package com.codegnan.oopassignment;

import java.util.Scanner;

public class FitnessTracker {
	// Private variables (Encapsulation)
    private int memberID;
    private int steps;

    // Constructor
    public FitnessTracker(int memberID, int steps) {
        this.memberID = memberID;
        this.steps = steps;
    }

    // Getters
    public int getMemberID() {
        return memberID;
    }

    public int getSteps() {
        return steps;
    }

    // Setters
    public void setMemberID(int memberID) {
        this.memberID = memberID;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    // Method 1: calcFromSteps
    public int calcFromSteps(int steps) {
        int calories = (int)(steps * 0.05);
        return Math.min(calories, 1000); // Cap at 1000
    }

    // Method 2: calcFixed
    public int calcFixed() {
        return 10; // Always 10 calories
    }

    // Method 3: calcStepsPlusFixed
    public int calcStepsPlusFixed(int steps) {
        int calories = (int)(steps * 0.05 + 10);
        return Math.min(calories, 1000); // Cap at 1000
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int memberID = sc.nextInt();
        int steps = sc.nextInt();
        int steps2 = sc.nextInt();
        int dummy = sc.nextInt(); // not used
        int steps3 = sc.nextInt();

        // Create object
        FitnessTracker ft = new FitnessTracker(memberID, steps);

        // Output results
        System.out.println(ft.calcFromSteps(steps2));
        System.out.println(ft.calcFixed());
        System.out.println(ft.calcStepsPlusFixed(steps3));
        System.out.println(ft.getMemberID());
        System.out.println(ft.getSteps());
    }

}
