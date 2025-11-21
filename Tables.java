/*WAP using for-loop,while-loop and do-while-loop to print table of given number*/

import java.util.Scanner;

class Tables{
	public static void main(String [] args)
	{
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int i=1,j=1;
		System.out.println("Using While Loop :");
		while(i<=10){
			System.out.println(n+" * "+i+" = "+n*i);
			i++;
		}
		System.out.println("");
		System.out.println("Using Do-While Loop :");
		do{
			System.out.println(n+" * "+j+" = "+n*j);
			j++;
		}while(j<=10);
		System.out.println("");
		System.out.println("Using For Loop");
		for(i=1;i<=10;i++)
		{
			System.out.println(n+" * "+i+" = "+n*i);
		}
	}
}