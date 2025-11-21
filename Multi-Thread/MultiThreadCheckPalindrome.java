// thread palindrom
import java.util.*;

class MultiThreadCheckPalindrome implements Runnable
{
	public void run()
	{
		System.out.println("This Thread is used to reverse the number :");
		Scanner sc = new Scanner(System.in);
		System.out.println("");
		System.out.println("Enter a number to Check Weather it is palindrome or not...");
		int num = sc.nextInt();
		int rev =0,m;
		int x = num;
		while(num>0)
		{
			m = num%10;
			rev = rev * 10 +m;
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
	public static void main(String [] args)
	{
		MultiThreadCheckPalindrome ob1 = new MultiThreadCheckPalindrome();
		Thread td1 = new Thread(ob1);
		td1.start();
	}
}
