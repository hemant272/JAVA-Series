// Check palindeome

import java.util.*;

class CheckPalindrome
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value to Check Palindrome : ");
		int num = sc.nextInt();
		int rev = 0,m;
		int x = num;
		while(num>0)
		{
			m = num%10;
			rev = rev * 10 + m;
			num = num / 10;
		}
		System.out.println("Reverse of "+x+" is : "+rev);
		if(x == rev)
		{
			System.out.println(x+" is a palindrome number");
		}
		else
		{
			System.out.println(x+" is not a palindrome number");
		}
	}
}


// int rev =0,m;
// 		int x = num;
// 		while(num>0)
// 		{
// 			m = num%10;
// 			rev = rev * 10 +m;
// 			num = num / 10;
// 		}
// 		System.out.println("Reverse of "+x+" is : "+rev);
// 		if(x == rev)
// 		{
// 			System.out.println(x+" is a palindrome number");
// 		}
// 		else
// 		{
// 			System.out.println(x+" is not a palindrome number");
// 		}
// 	}