  package LogicalCodes;

public class Class1
{
	public int reverse(int n)
	{
		int rev =0,m;
		while(n>0)
		{
			m = n%10;
			rev = rev * 10 +m;
			n = n / 10;
		}
		return rev;
	}
	
	public int isPalindrome(int n)
	{
		int x = reverse(n);
		if(x == n)
			return 1;
		else
			return 0;
	}
	
	public int factorial(int n)
	{
		int i,fact = 1;
		for(i=1;i<n;i++)
		{
			fact = fact *n;
		}
		return fact;
	}
	
	public int isArmstrong(int n)
	{
		int m,sum=0,temp=n;
		while(n!=0)
		{
			m=n%10;
			sum = sum +(m*m*m);
			n = n/10;
		}
		if(sum == temp)
			return 1;
		else
			return 0;
	}
}


// javac -d . file_nmae.java