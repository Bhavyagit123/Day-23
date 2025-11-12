package com.codegnan.oopassignment;

import java.util.Scanner;

public class LibraryFine {
	// Private variables for encapsulation
    private int bookID;
    private int overdueDays;

    // Constructor
    public LibraryFine(int bookID, int overdueDays) {
        this.bookID = bookID;
        this.overdueDays = overdueDays;
    }

    // Getters
    public int getBookID() {
        return bookID;
    }

    public int getOverdueDays() {
        return overdueDays;
    }

    // Setters
    public void setBookID(int bookID) {
        this.bookID = bookID;
    }

    public void setOverdueDays(int overdueDays) {
        this.overdueDays = overdueDays;
    }

    // Fine calculation methods (with capping at 1000)
    public int fineByDays(int days) {
        int fine = days * 5;
        return Math.min(fine, 1000);
    }

    public int fixedFine() {
        return 10; // always fixed at 10
    }

    public int fineByDaysPlusFixed(int days) {
        int fine = (days * 5) + 10;
        return Math.min(fine, 1000);
    }


   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int bookID = sc.nextInt();
        int overdueDays = sc.nextInt();
        int days2 = sc.nextInt();
        int dummy = sc.nextInt(); // not used, just to match input
        int days3 = sc.nextInt();

        LibraryFine lf = new LibraryFine(bookID, overdueDays);

        // Output in required order
        System.out.println(lf.fineByDays(days2));
        System.out.println(lf.fixedFine());
        System.out.println(lf.fineByDaysPlusFixed(days3));
        System.out.println(lf.getBookID());
        System.out.println(lf.getOverdueDays());
    }

}
