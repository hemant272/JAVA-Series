package ArrayCodes;
import java.util.ArrayList;

public class Class2
{
	// Checks if a number is a palindrome
    public static boolean isPalindrome(int num) {
        int original = num, reversed = 0;
        while (num != 0) {
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        return original == reversed;
    }

    // Count how many palindromes are in the array
    public static int countPalindromes(int[] arr) {
        int count = 0;
        for (int n : arr) {
            if (isPalindrome(n)) count++;
        }
        return count;
    }

    // Check if a number is prime
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Count how many primes are in the array
    public static int countPrimes(int[] arr) {
        int count = 0;
        for (int n : arr) {
            if (isPrime(n)) count++;
        }
        return count;
    }

    // Check if a number is Armstrong
    public static boolean isArmstrong(int num) {
        int sum = 0, temp = num;
        int digits = String.valueOf(num).length();
        while (temp != 0) {
            int d = temp % 10;
            sum += Math.pow(d, digits);
            temp /= 10;
        }
        return sum == num;
    }

    // Return a list of Armstrong numbers in the array
    public static ArrayList<Integer> findArmstrongNumbers(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int n : arr) {
            if (isArmstrong(n)) result.add(n);
        }
        return result;
    }

    // Return all even numbers in the array
    public static ArrayList<Integer> findEven(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int n : arr) {
            if (n % 2 == 0) result.add(n);
        }
        return result;
    }

    // Return all odd numbers in the array
    public static ArrayList<Integer> findOdd(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int n : arr) {
            if (n % 2 != 0) result.add(n);
        }
        return result;
    }

    // Find the largest number in the array
    public static int findLargest(int[] arr) {
        int max = arr[0];
        for (int n : arr) {
            if (n > max) max = n;
        }
        return max;
    }

    // Find the smallest number in the array
    public static int findSmallest(int[] arr) {
        int min = arr[0];
        for (int n : arr) {
            if (n < min) min = n;
        }
        return min;
    }
}