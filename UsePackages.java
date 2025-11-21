import ArrayCodes.Class_2;
class UsePackages
{
	public static void main(String [] args)
	{
		//Class1 cc = new Class1();
		Class_2 cc1 = new Class_2();
		System.out.println("Testing");
		
		int x = cc1.countPalindrome();
		System.out.println("count of palindrome is :"+x);
		
		int y = cc1.countPrime();
		System.out.println("count of Prime is :"+y);
		
		int z = cc1.countArmstrong();
		System.out.println("count of Armstrong is :"+y);
		
		int a = cc1.MatrixSum();
		System.out.println("Sum of Matrix is :"+a);
		
		cc1.MatrixTranspose();
	}
}


/*
int p = 123;
		int x = cc.reverse(123);
		System.out.println("Reverse number of "+p+" is : "+x);
		
		int res = cc.isPalindrome(123321);
		if (res == 1)
			System.out.println("This is Palindrome Number");
		else
			System.out.println("This is not palindrome Number");
		
		int k = cc.factorial(6);
		System.out.println("factorial is "+k);
		
		int j = cc.isArmstrong(153);
		if(j==1)
			System.out.println("This is Armstrong Number");
		else
			System.out.println("This is not Armstrong Number");
*/