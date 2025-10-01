//********************************************************************
//
//  Author:       Afaq Ahmad
//
//  Program #:    4
//
//  File Name:    Program4
//
//  Course:       ITSE 2321 Object-Oriented Programming
//
//  Due Date:     09-30-2025
//
//  Instructor:   Prof. Fred Kumi
//
//  Chapter:       Chapter 4: Control Statements Part 1
//
//  Description:  program that computes the weekly gross pay of employees.
//
//********************************************************************
import java.util.Scanner;

public class Program4
{
    //***************************************************************
    //
    //  Method:       main
    //
    //  Description:  The main method of the program
    //
    //  Parameters:   String array
    //
    //  Returns:      N/A
    //
    //**************************************************************
    public static void main(String[] args)
    {

        Scanner input = new Scanner(System.in);
        int idNumber = 0;
        double hourlyPayRate = 0;
        int numberOfHoursWorked = 0;
        int overtime = 0;
        int regularHours = 0;
        int totalHours = 0;
        double regularPay = 0;
        double overtimePay = 0;
        double grossPay = 0;
        double netPay = 0;
        double deductions = 0;
        double taxAmount = 0.0;

        developerInfo();

        // Prompt and read employee details
        System.out.print("Please enter the Employee's ID number: ");
        idNumber = input.nextInt();
        System.out.print("Please enter the Employee's Hourly Pay Rate: ");
        hourlyPayRate = input.nextDouble();
        System.out.print("Please enter the Employee's Number of Hours Worked: ");
        numberOfHoursWorked = input.nextInt();

        // Determine regular and overtime hours
        // If hours worked > 40, the extra hours are overtime
        if (numberOfHoursWorked > 40) {
            regularHours = 40;
            overtime = numberOfHoursWorked - 40;
        } else {
            regularHours = numberOfHoursWorked;
            overtime = 0;
        }
        // Total hours worked is the sum of regular and overtime
        totalHours = numberOfHoursWorked;

        // Calculate pay amounts
        regularPay  = regularHours * hourlyPayRate;     // pay for first 40 hours
        overtimePay = overtime * (1.5 * hourlyPayRate); // overtime at 1.5x
        grossPay    = regularPay + overtimePay;         // gross pay before deductions

        // Apply tax only if gross pay is greater than $750
        if (grossPay > 750.0) {
            taxAmount = grossPay * 0.1275;
        }
        // Deductions are always parking + any tax
        deductions = taxAmount + 35;
        // Net pay is gross minus deductions
        netPay = grossPay - deductions;

        // Display pay stub with formatted values
        System.out.printf("ID Number:      %d%n", idNumber);
        System.out.printf("Pay Rate:       $%.2f%n", hourlyPayRate);
        System.out.printf("Regular Hours:  %d%n", regularHours);
        System.out.printf("Overtime Hours: %d%n", overtime);
        System.out.printf("Total Hours:    %d%n", totalHours);
        System.out.printf("Regular Pay:    $%.2f%n", regularPay);
        System.out.printf("Overtime Pay:   $%.2f%n", overtimePay);
        System.out.printf("Gross Pay:      $%.2f%n", grossPay);
        System.out.printf("Tax:            %.2f%n", taxAmount);
        System.out.printf("Deductions:     $%.2f%n", deductions);
        System.out.printf("Net Pay:        $%.2f%n", netPay);

    } // End of the main method

    //***************************************************************
    //
    //  Method:       developerInfo
    //
    //  Description:  The developer information method of the program
    //
    //  Parameters:   None
    //
    //  Returns:      N/A
    //
    //**************************************************************
    public static void developerInfo()
    {
        System.out.println("Name:     Afaq Ahmad");
        System.out.println("Course:   ITSE 2321 Object-Oriented Programming");
        System.out.println("Program:  Four");
        System.out.println("Due Date: 09-30-2025\n");
    } // End of the developerInfo method
}
