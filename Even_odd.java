/*WAP check the number is even or odd with remainder*/

import java.util.Scanner;

class Even_odd
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		int a;
		a = sc.nextInt();
		
		if (a % 2 == 0){
			int x = a%2;
			System.out.println("The result of modulus operation is : "+x);
			System.out.println("This is EVEN number");
		}
		else{
			int x = a%2;
			System.out.println("The result of modulus operation is : "+x);
			System.out.println("This is ODD number");
		}
	}
}