/* WAP to apply below condition
	-if user press 1 check greater of 2 number
	-if user press 2 check positive or negative
	-if user press 3 check even or odd
	-if no match then print No data found
*/

import java.util.Scanner;

class Mix_of_all
{
	public static void main(String [] args)
	{
		System.out.println("Press 1 for check greater of 2 number :");
		System.out.println("press 2 for check positive or negative :");
		System.out.println("press 3 for check even or odd :");
		
		Scanner sc = new Scanner(System.in);
		int choice;
		choice = sc.nextInt();
		
		if(choice == 1){
			System.out.println("Enter 2 numbers to check greater of them");
			int a,b;
			a = sc.nextInt();
			b = sc.nextInt();
			if (a > b)
				System.out.println("A is Greater than B");
			else
				System.out.println("B is Greater than A");
		}
		else if(choice == 2){
			System.out.println("Enter a number to check positive or negative");
			int a;
			a = sc.nextInt();
			if (a > 0)
				System.out.println("This number is Positive");
			else
				System.out.println("This is Negative Number");
		}
		else if(choice == 3){
			System.out.println("Enter a number to check Even or Odd");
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
		else {
			System.out.println("No Match Found ??");
		}
	}
}