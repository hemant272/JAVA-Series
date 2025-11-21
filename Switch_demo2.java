/*Read Character from user A or a*/

import java.util.Scanner;

class Switch_demo2{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter alphabet : ");
		char alphabet = sc.next().charAt(0);
		
		switch(alphabet){
			case 'A' || 'a':
				System.out.println("Enter number to check positive or negative");
				int a;
				a = sc.nextInt();
				if (a < 0)
					System.out.println("A is negative number");
				else
					System.out.println("A is positive number");
				break;
			
			case 'B' || 'b':
				System.out.println("Enter 2 numbers to check greater of them");
				int a,b;
				a = sc.nextInt();
				b = sc.nextInt();
				if (a > b)
					System.out.println("A is Greater than B");
				else
					System.out.println("B is Greater than A");
				break;
			default : 
				System.out.println("No matching Found!");
		}
	}
}
