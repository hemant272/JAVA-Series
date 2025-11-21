/**/

import java.util.Scanner;

class Switch_demo{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int input = sc.nextInt();
		
		switch(input)
		{
			case 1:
				System.out.println("you enter : "+input);
				break;
			case 2:
				System.out.println("you enter :: "+input);
				break;
			default:
				System.out.println("No matching option");
		}
	}
}