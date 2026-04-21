//Priestly
// 02/24/2026
// File Processing - ctect120
// step 1
import java.util.*;
import java.io.*;

public class Main
{
    public static void main(String[] args) throws FileNotFoundException
    {
        //step 2: Point to the specific file name requested
        File myFile = new File("ctec120.txt");
        Scanner inputFile = new Scanner(myFile);

        //step 3: Variables
        String firstName, lastName, location;
        int age;
        double hourlyWage, salary, totalSalary = 0;
        int count = 0;

        System.out.println("PROCESSING FILE: ctec120.txt");
        System.out.println("------------------------------------------------------------");

        // step 4: End-Of-File (EOF) While Loop
        while (inputFile.hasNext())
        {// begine while

            // Reading data row by row
            firstName = inputFile.next();
            lastName = inputFile.next();
            age = inputFile.nextInt();
            hourlyWage = inputFile.nextDouble();
            location = inputFile.next();

            // Processing data
            salary = hourlyWage * 40; // Weekly Salary calculation
            totalSalary += salary;
            count++;

            // Outputting data to console
            System.out.println("Name: " + firstName + " " + lastName);
            System.out.println("Age: " + age + " | Location: " + location);
            System.out.printf("Weekly Salary: $%.2f\n", salary);
            System.out.println("------------------------------------------------------------");

        }// end while

        // step 5: Calculate and output average
        if (count > 0)
        {// begine if
            double averageSalary = totalSalary / count;
            System.out.printf("FINAL AVERAGE SALARY: $%.2f\n", averageSalary);
        }// end if
        else
        {// begine else
            System.out.println("No data found in ctect120.txt");
        }// end else

        // step 6: Close file
        inputFile.close();

    }
}