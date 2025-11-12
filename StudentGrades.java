package com.codegnan.oopassignment;

import java.util.Scanner;

public class StudentGrades {
	// Private variables for encapsulation
    private int studentID;
    private int[] grades;

    // Constructor
    public StudentGrades(int studentID, int[] grades) {
        this.studentID = studentID;
        this.grades = grades;
    }

    // Getters
    public int getStudentID() {
        return studentID;
    }

    public int getGradesSum() {
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return sum;
    }

    // Setters
    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public void setGrades(int[] grades) {
        this.grades = grades;
    }

    // Method 1: Compute average of array (rounded down)
    public int averageGrade(int[] arr) {
        if (arr.length == 0) return 0;
        int sum = 0;
        for (int g : arr) {
            sum += g;
        }
        int avg = sum / arr.length;
        return Math.min(avg, 100); // Cap at 100
    }

    // Method 2: Adjust single grade (+5)
    public int adjustGrade(int grade) {
        int adjusted = grade + 5;
        return Math.min(adjusted, 100); // Cap at 100
    }

    // Method 3: Average + 10 (rounded down)
    public int averagePlusBonus(int[] arr) {
        if (arr.length == 0) return 0;
        int sum = 0;
        for (int g : arr) {
            sum += g;
        }
        int avg = sum / arr.length;
        int result = avg + 10;
        return Math.min(result, 100); // Cap at 100
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Student ID
        int id = sc.nextInt();

        // Read grades for setter
        int n = sc.nextInt();
        int[] grades = new int[n];
        for (int i = 0; i < n; i++) {
            grades[i] = sc.nextInt();
        }

        // Create object
        StudentGrades student = new StudentGrades(id, grades);

        // Input for method 1
        int n2 = sc.nextInt();
        int[] arr1 = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr1[i] = sc.nextInt();
        }

        // Input for method 2
        int grade = sc.nextInt();

        // Input for method 3
        int n3 = sc.nextInt();
        int[] arr3 = new int[n3];
        for (int i = 0; i < n3; i++) {
            arr3[i] = sc.nextInt();
        }

        // Output results
        System.out.println(student.averageGrade(arr1));
        System.out.println(student.adjustGrade(grade));
        System.out.println(student.averagePlusBonus(arr3));
        System.out.println(student.getStudentID());
        System.out.println(student.getGradesSum());
    }

}
