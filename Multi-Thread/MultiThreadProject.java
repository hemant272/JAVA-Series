// Develop a multithread code to perform below ops
// 	-Record Username and Password of User - signup
// 	-ask user about username and password which is already recorded to check the user is existed or not
// 	-if user exist tell you are valid userr else invalid user

import java.util.*;
class MultiThreadProject extends Thread
{
	synchronized void Signup()
	{
		String Username = "HemantG";
		String Password = "Shiv@2021";

		Scanner sc= new Scanner(System.in);
		System.out.println("Enter UserName : ");
		String Uname = sc.nextLine();
		System.out.println("Enter password : ");
		String Pass = sc.nextLine();

		if(Uname.equals(Username) && Pass.equals(Password))
		{
			System.out.println("You are Valid User !");
		}
		else
		{
			System.out.println("You are not valid User !");
		}
	}
	public void run()
	{
		Signup();
	}
	public static void main(String [] args)
	{
		MultiThreadProject ob1 = new MultiThreadProject();
		ob1.start();
	}
}