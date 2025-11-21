/*WAP to find prime Number*/
import java.util.Scanner;

class PrimeCheck{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number :");
		int n = sc.nextInt();
		int status = 0,i;
		for(i=2;i<n;i++){
			if(n%i==0)
			{
				status =1;
				break;
			}
		}
		if(status == 0);
		{
			System.out.println("Number is Prime");
		}
		else
		{
			System.out.println("Number is not Prime");
		}
	}
}