//Count Digits of a number

//Sum of n numbers
public class SumOfN {
    public static int sum(int n) {
        // Base case
        if (n <= 0) {
            return 0;
        }
        // Recursive step
        return n + sum(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(sum(5)); // Output: 15
    }
}

//Print numbers from 1 to n
public class PrintNumbers {
    public static void print1ToN(int n) {
        // Base case
        if (n <= 0) {
            return;
        }
        // Recursive step happens before printing
        print1ToN(n - 1);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        print1ToN(5); // Output: 1 2 3 4 5
    }
}

//Fibonacci series
public class FibonacciSeries {
    public static int fibonacci(int n) {
        // Base cases
        if (n <= 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        }
        // Recursive step
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int terms = 6;
        for (int i = 0; i < terms; i++) {
            System.out.print(fibonacci(i) + " "); // Output: 0 1 1 2 3 5
        }
    }
}

