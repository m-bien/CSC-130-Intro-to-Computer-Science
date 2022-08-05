package GoodMLab4;

import java.util.Scanner;
/**
 * My words and actions will reflect Academic Integrity.
 * I will not cheat or lie or steal in academic matters.
 * I will promote integrity in the UNCG community.
 * Madelyn Good     9/28/21
 */

// Lab Four

/*
   Madelyn Good
   CSC 130-01
**/
public class GoodMLab4 {
    public static void main(String[] args) {
        System.out.println("Lab Four");
        System.out.println("Madelyn Good");
        System.out.println("CSC 130-01");
        System.out.println();
        System.out.println("This program will work with the Math and Random classes.");
        System.out.println("The program will use some of the Escape Characters");
        System.out.println("It will also demonstrate working with the char and String data types.");
        
        // ----- part 1 -----
        System.out.println();
        System.out.println("Working with the Math and Random classes & the Escape Characters");
       
        // values
        double realNumber1 = 5.5;
        double realNumber2 = 2.37;
        double realNumber3 = 5.0;
        double realNumber4 = 1.14;
        double realNumber5 = 0.0;
        int integerNumber = 0;
        
        System.out.println();
       
        // ceiling & floor
        System.out.println("The ceiling is " + Math.ceil(realNumber1) + "\t\t\t The floor is " + Math.floor(realNumber2));
        
        // square root & cosine
        System.out.println("The square root is " + Math.sqrt(realNumber3) + "\t The cosine is " + Math.cos(realNumber4));
         
        // random 
        integerNumber = (int)(Math.random() * (50 - 1));
        realNumber5 = (double)(Math.random() * (8.7 - 2.5));
        System.out.println("integerNumber\'s value is " + integerNumber + "\t\t realNumber5\'s value is " + realNumber5);
       
        // min & max
        System.out.println("The minimum number of " + realNumber1 + " and " + realNumber2 + " is " + Math.min(realNumber1, realNumber2));
        System.out.println("The maximum number of " + realNumber3 + " and " + realNumber4 + " is " + Math.max(realNumber3, realNumber4));
        
       
        // ----- part 2 -----
        System.out.println();
        System.out.println("Working with the char and string methods");
        
        // values
        String firstName = "";
        char middleInitial = '0';
        char symbol = '0';
        String lastName = "";
        String fullName = "";
        String herName = "Pamela";
        String hisName = "Bill";
        int indexWhere = 0;
        int length = 0;
        
        // user input
        Scanner scanner = new Scanner(System.in);
        System.out.println();
        
        System.out.print("Enter your first name: ");
        firstName = scanner.next();
        System.out.print("Enter your middle initial: ");
        middleInitial = scanner.next().charAt(0);
        System.out.print("Enter your last name: ");        
        lastName = scanner.next();
        
        // user fullName
        System.out.println();
        System.out.println("The first name in upper case is " + firstName.toUpperCase());
        System.out.println("The first name in lower case is " + firstName.toLowerCase());
        System.out.println();
        fullName = firstName + " " + middleInitial + "." + " " + lastName;
        System.out.println("Your full name is " + fullName);   
        
        // user fullName length
        System.out.println();
        length = fullName.length();
        System.out.println("The full name, including spaces is " + length + " characters long");
        
        // compare names
        System.out.println();
        if (firstName.compareTo(herName) < 0) {
            System.out.println("The names in alphabetical order are " + firstName + " and then " + herName);
        }
        else {
            System.out.println("The names in alphabetical order are " + herName + " and then " + firstName);
        }
        
        // Pamela substring
        System.out.println();
        System.out.println("Hi, " + herName.substring(0,3) + "!");
        
        // Bill index
        System.out.println();
        indexWhere = hisName.indexOf('l');
        System.out.println("The first letter l in Bill's name is at the index of " + indexWhere);
        
        // unicode symbol
        System.out.println();
        symbol = '\u20ac';
        System.out.println("The symbol for the Euro sign is " + symbol);
            
    }
    
}
