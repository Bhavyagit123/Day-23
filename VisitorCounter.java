package com.codegnan.oopassignment;

import java.util.Scanner;

public class VisitorCounter {
	// 🔒 Private variables (Encapsulation)
    private int museumID;
    private int[] dailyVisitors;

    // Constructor
    public VisitorCounter(int museumID, int[] dailyVisitors) {
        this.museumID = museumID;
        this.dailyVisitors = dailyVisitors;
    }

    // Getter for museumID
    public int getMuseumID() {
        return museumID;
    }

    // Getter for total visitors (capped at 100000)
    public int getTotalVisitors() {
        int sum = 0;
        for (int v : dailyVisitors) {
            sum += v;
        }
        return Math.min(sum, 100000);
    }

    // Setter for museumID
    public void setMuseumID(int museumID) {
        this.museumID = museumID;
    }

    // Setter for dailyVisitors
    public void setDailyVisitors(int[] dailyVisitors) {
        this.dailyVisitors = dailyVisitors;
    }

    // Method 1 → total visitors for given days (capped at 100000)
    public int computeTotal(int[] arr) {
        int sum = 0;
        for (int v : arr) {
            sum += v;
        }
        return Math.min(sum, 100000);
    }

    // Method 2 → adjusted visitors (+10%)
    public int computeAdjustedVisitors(int visitors) {
        double adjusted = visitors * 1.1;
        return (int) Math.round(adjusted);
    }

    // Method 3 → total visitors + 500 (capped at 100000)
    public int computeTotalPlusEvent(int[] arr) {
        int sum = 0;
        for (int v : arr) {
            sum += v;
        }
        sum += 500;
        return Math.min(sum, 100000);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Museum ID
        int id = sc.nextInt();

        // Input for setter (daily visitors)
        int n = sc.nextInt();
        int[] visitors = new int[n];
        for (int i = 0; i < n; i++) {
            visitors[i] = sc.nextInt();
        }

        // Create object
        VisitorCounter vc = new VisitorCounter(id, visitors);

        // Input for method 1
        int n2 = sc.nextInt();
        int[] arr1 = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr1[i] = sc.nextInt();
        }

        // Input for method 2
        int singleDay = sc.nextInt();

        // Input for method 3
        int n3 = sc.nextInt();
        int[] arr3 = new int[n3];
        for (int i = 0; i < n3; i++) {
            arr3[i] = sc.nextInt();
        }

        // Outputs
        System.out.println(vc.computeTotal(arr1));             // Method 1
        System.out.println(vc.computeAdjustedVisitors(singleDay)); // Method 2
        System.out.println(vc.computeTotalPlusEvent(arr3));    // Method 3
        System.out.println(vc.getMuseumID());                  // Getter 1
        System.out.println(vc.getTotalVisitors());             // Getter 2
    }

}
