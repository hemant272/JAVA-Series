/* WAP to apply below conditions -
	-if user press 1 print sunday
	-if user press 2 print Monday
	-same for all days
	-if no match than print no input match
*/

import java.util.Scanner;
class Else_If
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("press number ");
		int a;
		a = sc.nextInt();
		if(a == 1){
			System.out.println("Sunday");
		}
		else if(a == 2)
		{
			System.out.println("Monday");
		}
		else if(a == 3)
		{
			System.out.println("Tuesday");
		}
		else if(a == 3)
		{
			System.out.println("Wednesday");
		}
		else if(a == 4)
		{
			System.out.println("Thursday");
		}
		else if(a == 5)
		{
			System.out.println("Friday");
		}
		else if(a == 6)
		{
			System.out.println("Saturday");
		}
		else
		{
			System.out.println("No Match Found");
		}
	}
}