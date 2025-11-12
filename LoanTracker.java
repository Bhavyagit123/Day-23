package com.codegnan.oopassignment;

import java.util.Scanner;

public class LoanTracker {
	 // Private variables (Encapsulation)
    private int memberID;
    private int[] loanDays;

    // Constructor
    public LoanTracker(int memberID, int[] loanDays) {
        this.memberID = memberID;
        this.loanDays = loanDays;
    }

    // Getter for memberID
    public int getMemberID() {
        return memberID;
    }

    // Getter for total loan days (capped at 365)
    public int getTotalLoanDays() {
        int sum = 0;
        for (int d : loanDays) {
            sum += d;
        }
        return Math.min(sum, 365);
    }

    // Setter for memberID
    public void setMemberID(int memberID) {
        this.memberID = memberID;
    }

    // Setter for loanDays
    public void setLoanDays(int[] loanDays) {
        this.loanDays = loanDays;
    }

    // Method 1: Compute total loan days from given array
    public int computeTotalDays(int[] arr) {
        int sum = 0;
        for (int d : arr) {
            sum += d;
        }
        return Math.min(sum, 365);
    }

    // Method 2: Compute extended loan for one book (+2 days)
    public int computeExtendedDay(int day) {
        int result = day + 2;
        // Note: cap applies globally but display before cap as per problem statement
        return result;
    }

    // Method 3: Compute total loan days + 5 system overhead
    public int computeTotalPlusOverhead(int[] arr) {
        int sum = 0;
        for (int d : arr) {
            sum += d;
        }
        sum += 5;
        return Math.min(sum, 365);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input member ID
        int id = sc.nextInt();

        // Input for setter (loan days array)
        int n = sc.nextInt();
        int[] loans = new int[n];
        for (int i = 0; i < n; i++) {
            loans[i] = sc.nextInt();
        }

        // Create object
        LoanTracker lt = new LoanTracker(id, loans);

        // Input for method 1
        int n2 = sc.nextInt();
        int[] arr1 = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr1[i] = sc.nextInt();
        }

        // Input for method 2
        int singleLoan = sc.nextInt();

        // Input for method 3
        int n3 = sc.nextInt();
        int[] arr3 = new int[n3];
        for (int i = 0; i < n3; i++) {
            arr3[i] = sc.nextInt();
        }

        // Output results
        System.out.println(lt.computeTotalDays(arr1));
        System.out.println(lt.computeExtendedDay(singleLoan));
        System.out.println(lt.computeTotalPlusOverhead(arr3));
        System.out.println(lt.getMemberID());
        System.out.println(lt.getTotalLoanDays());
    }

}
