/*WAP to check the given no is positive or negative*/


import java.util.Scanner;
class Positive_negative
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		int a;
		a = sc.nextInt();
		
		if (a > 0)
			System.out.println("This number is Positive");
		else
			System.out.println("This is Negative Number");
	}
}