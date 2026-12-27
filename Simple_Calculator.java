// ----------------------------------------------< for any JDK module >------------------------------------------------------------------------------------------------------------------

// Using switch Statement below :-

import java.util.Scanner;

public class day_1 {
    public static void main(String[] args) {
        runCalculator();                                           // Calling the method to run the calculator logic
    }

    static void runCalculator()                                    // Method to run the calculator logic
    {
        Scanner scan = new Scanner(System.in);                     // Using Scanner to read input from the user

        System.out.print("Type any operator = ");
        String op = scan.nextLine().trim();                        // Added trim() to remove leading/trailing whitespace

        System.out.print("First number = ");
        double a = scan.nextDouble();

        System.out.print("Second number = ");
        double b = scan.nextDouble();

        switch (op) {
            case "+":
                System.out.println("Addition = " + (a + b));
                break;
            case "-":
                System.out.println("Subtraction = " + (a - b));
                break;
            case "*":
                System.out.println("Multiplication = " + (a * b));
                break;
            case "/":
                System.out.println(b == 0 ? "Error: Division by zero" : "Division = " + (a / b));     // Added check for division by zero
                break;
            default:
                System.out.println("Invalid operator");
        }
    }
}



// Using if-else Statement below :-

import java.util.Scanner;

public class day_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);                     // Using Scanner to read input from the user

        System.out.print("Type any operator = ");
        char op = sc.next().charAt(0);                           // Read the operator as a character

        System.out.print("First number = ");
        double a = sc.nextDouble();

        System.out.print("Second number = ");
        double b = sc.nextDouble();

        if (op == '+') {
                System.out.println("Addition = " + (a + b));
            }
        else if (op == '-') {
                System.out.println("Subtraction = " + (a - b));
            }
        else if (op == '*') {
                System.out.println("Multiplication = " + (a * b));
            }
        else if (op == '/') {
                System.out.println("Division = " + (a / b));
            }
    }
}


//----------------------------------------------< Only for after JDK 25 modules >------------------------------------------------------------------------------------------------------------------


void main()
{
    double a,b;
    String op = IO.readln("Type any operator = ").trim();     // Read operator and remove whitespace
    a = Double.parseDouble(IO.readln("First number = ").trim());        // Read first number, (Double.parseDouble converts String to double)
    b = Double.parseDouble(IO.readln("Second number = ").trim());
    switch(op)
    {
        case "+":
            IO.println("Addition = " + (a+b));
            break;
        case "-":
            IO.println("Subtraction = " + (a-b));
            break;
        case "*":
            IO.println("Multiplication = " + (a*b));
            break;
        case "/":
            IO.println("Division = " + (a/b));
            break;
        default:
            IO.println("Invalid operator");
    }
}
