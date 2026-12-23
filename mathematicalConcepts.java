//Count digits of a number
class CountDigitsOfNumber {
    public static void main(String[] args) {
        int n=23423573, count = 0;
        while(n>0){
            int ld = n%10;
            count = count + 1;
            n=n/10;
        }
        System.out.println(count);
    }
}

// Prints the digits of a number by traversing the number.
class DigitsOfNumber {
    public static void main(String[] args) {
       int n=34534543;
       while(n>0){
          int ld=n%10;
          System.out.println(ld);
          n=n/10;
       }
    }
}
/*Write a program that gets n as input and print the number of digits in the number

Testcase 1 :

Input : 

325345

Expected output:

6*/

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int count = 0;
    
        while(n>0){
            int ld = n%10;
            count = count + 1;
            n=n/10;
        }
        System.out.println(count);
    }
}

/*
Given a positive integer n, find the sum of the first and the last digit of n.

 Examples:

Input: n = 12345
Output: 6
Explanation: 1st and last digits are 1 and 5.
*/
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        // If n is a single digit, return n directly (change to n * 2 if problem requires adding it twice)
        if (n < 10) {
            System.out.println(n);
            return;
        }

        int lastDigit = n % 10;
        while (n >= 10) {
            n = n / 10; // Strips digits until only the first digit remains
        }
        int firstDigit = n;

        System.out.println(firstDigit + lastDigit);
    }
}

}
/*Write a program that gets n as input and print all the prime numbers till that number.

Testcase 1 :

Input : 

5

Expected output:

2 3 5 */
class PrimeNumbersTillN {
    public static void main(String[] args) {
       int n=9;
    for(int x=2;x<=n;x++){
        int flag = 0;
        for(int i=2;i<x;i++){
            if(x%i==0){
                flag = 1;
            }
        }
        if(flag==0){
            System.out.println(x);
        }
    }
    }
}
