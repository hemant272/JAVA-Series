import java.util.Scanner;
class AlgebricalLogics
{
	class Inner1
	{
		Scanner sc = new Scanner(System.in);
		class Reverse
		{
			public void reverseNumber() 
			{
				System.out.println("Enter a number to create reverse of it : ");
				
				int reversed = 0,num;
				num = sc.nextInt();
				while (num != 0) 
				{
					reversed = reversed * 10 + num % 10;
					num /= 10;
				}
				System.out.println(reversed);
				System.out.println("--------------------*****--------------------");
				System.out.println("");
			}
		}	
		class CheckPalindrome
		{
			public void isPalindrome()
			{
				System.out.println("Enter a number to Check Palindrome : ");
				int reversed = 0,num;
				num = sc.nextInt();
				int temp = num;
				while (num != 0) 
				{
					reversed = reversed * 10 + num % 10;
					num /= 10;
				}
				
				if(temp == reversed)
				{
					System.out.println(temp+" is palindrome Number.");
				}
				else
				{
					System.out.println(temp+" is not Palindrome Number");
				}
				System.out.println("--------------------*****--------------------");
				System.out.println("");
			}
		}	
		class CheckArmstrong
		{
			
		}
		class Prime
		{
			
		}
		class LargestElement
		{
			
		}
		class SmallestElement
		{
			
		}
		class CountPrime
		{
			
		}
		class CountArmstrong
		{
			
		}
		class MatrixAdd
		{
			
		}
		class MatrixDiagonal
		{
			
		}
	}
	public static void main(String [] args)
	{
		AlgebricalLogics obj = new AlgebricalLogics();
		AlgebricalLogics.Inner1 InnerObj = obj.new Inner1();
		Inner1.Reverse rev = InnerObj.new Reverse();
		
		Inner1.CheckPalindrome Cp = InnerObj.new CheckPalindrome();
		
		rev.reverseNumber();
		Cp.isPalindrome();
		
	}
}



/*WAP to perform below ops

Algebrecal-Logics
{
	Inner1
	{
		reverse
		palindrome
		armstrong
		prime
		largest-element
		smallest element
		count prime
		count armstrong
		matrix-add-
		matrix-diagonals
		
	}
}*/
