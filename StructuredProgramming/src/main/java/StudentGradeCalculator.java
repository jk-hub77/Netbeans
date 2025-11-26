
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class StudentGradeCalculator {
     public static void main(String[] args) {
 // 1. Sequence: Input and calculation steps
 Scanner input = new Scanner(System.in);

 System.out.print("Enter marks (0 - 100): ");
 int marks = input.nextInt();
 char grade;
 // 2. Selection: Decision structure
 if (marks >= 80) {
 grade = 'A';
 } else if (marks >= 70) {
 grade = 'B';
 } else if (marks >= 60) {
 grade = 'C';
 } else if (marks >= 50) {
 grade = 'D';
 } else {
 grade = 'F';
 }
 // 3. Iteration: Option to repeat
 System.out.println("You scored: " + grade);

 input.close();
 }

    
}
