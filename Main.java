import LogicalCodes.LogicalOps;
import ArrayCodes.Class2;
class Main
{
	public static void main(String[] args) 
	{
		int[] numbers = {121, 153, 7, 22, 44, 371, 12, 5};
		
        System.out.println("Reverse of 1234: " + LogicalOps.reverseNumber(1234));
        System.out.println("Is 121 Palindrome? " + LogicalOps.isPalindrome(121));
        System.out.println("Factorial of 5: " + LogicalOps.factorial(5));
        System.out.println("Is 153 Armstrong? " + LogicalOps.isArmstrong(153));
		
		System.out.println("---------Array Codes starts From Here ---------");
        System.out.println("Count of Palindromes: " + Class2.countPalindromes(numbers));
        System.out.println("Count of Primes: " + Class2.countPrimes(numbers));
        System.out.println("Armstrong Numbers: " + Class2.findArmstrongNumbers(numbers));
        System.out.println("Even Numbers: " + Class2.findEven(numbers));
        System.out.println("Odd Numbers: " + Class2.findOdd(numbers));
        System.out.println("Largest Number: " + Class2.findLargest(numbers));
        System.out.println("Smallest Number: " + Class2.findSmallest(numbers));
	}
}