package com.codegnan.oopassignment;

import java.util.Scanner;

public class InventoryStock {
	// Private variables for encapsulation
    private int inventoryID;
    private int[] prices;

    // Constructor
    public InventoryStock(int inventoryID, int[] prices) {
        this.inventoryID = inventoryID;
        this.prices = prices;
    }

    // Getters
    public int getInventoryID() {
        return inventoryID;
    }

    public int getPricesSum() {
        int sum = 0;
        for (int price : prices) {
            sum += price;
        }
        return Math.min(sum, 10000); // Cap at 10000
    }

    // Setters
    public void setInventoryID(int inventoryID) {
        this.inventoryID = inventoryID;
    }

    public void setPrices(int[] prices) {
        this.prices = prices;
    }

    // Method 1: Compute total stock value (sum of array)
    public int totalStockValue(int[] arr) {
        int sum = 0;
        for (int val : arr) {
            sum += val;
        }
        return Math.min(sum, 10000); // Cap at 10000
    }

    // Method 2: Single item adjusted value (price × 1.1)
    public int adjustedSingleItemValue(int price) {
        int value = (int) (price * 1.1);
        return Math.min(value, 10000); // Cap at 10000
    }

    // Method 3: Array sum + 100
    public int arraySumPlusFixed(int[] arr) {
        int sum = 0;
        for (int val : arr) {
            sum += val;
        }
        sum += 100;
        return Math.min(sum, 10000); // Cap at 10000
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Inventory ID
        int id = sc.nextInt();

        // Read array for setter
        int n = sc.nextInt();
        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        // Create object
        InventoryStock inv = new InventoryStock(id, prices);

        // Method 1 input
        int n2 = sc.nextInt();
        int[] arr1 = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr1[i] = sc.nextInt();
        }

        // Method 2 input
        int price = sc.nextInt();

        // Method 3 input
        int n3 = sc.nextInt();
        int[] arr3 = new int[n3];
        for (int i = 0; i < n3; i++) {
            arr3[i] = sc.nextInt();
        }

        // Output results
        System.out.println(inv.totalStockValue(arr1));
        System.out.println(inv.adjustedSingleItemValue(price));
        System.out.println(inv.arraySumPlusFixed(arr3));
        System.out.println(inv.getInventoryID());
        System.out.println(inv.getPricesSum());
    }

}
