/* WAP to read first_name And last_name from user*/

import java.util.Scanner;
class F_nameL_name{
	public static void main(String[] args){
		String F_name,L_name;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your First name : ");
		F_name = sc.nextLine();
		System.out.println("Enter your Last name : ");
		L_name = sc.nextLine();
		System.out.println("First name is : "+ F_name);
		System.out.println("Last name is : "+ L_name);
		
		System.out.println("Full name is : "+F_name+" "+L_name);
	}
}