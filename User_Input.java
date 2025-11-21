/* How to read input from USER */

import java.util.Scanner;

class User_Input{
	public static void main(String [] args){
		int x;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		x = sc.nextInt();
		System.out.println("X is : "+x);
	}
}