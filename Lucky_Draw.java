//A four digit number is called lucky if the sum of first two digits is equal to the sum of last two digits. Write a program to check whether the given four digit number is lucky or not.
// For example, 1230 is a lucky number because 1 + 2 = 3 + 0. But 1234 is not a lucky number because 1 + 2 != 3 + 4.

code:-

import java.util.Scanner;
public class day_5 {
    public static void main(String[] args) {
        System.out.print("Enter your four digit number:- ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        //ABCD
        int fourthDigit = n % 10;             // D
        int thirdDigit = ( n / 10 ) % 10;     // ABC % 10 = C
        int secondDigit = ( n / 100 ) % 10;   // AB % 10 = B
        int firstDigit = ( n / 1000 ) % 10;   // A % 10 = A

        if (firstDigit + secondDigit == thirdDigit + fourthDigit)
        {
            System.out.println("You have got the LUCKY number! CONGRATULATIONS!!");
        }
        else
        {
            System.out.println("Sorry! for this time. Best of luck for the next.");
        }
    }
}
