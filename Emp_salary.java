/*WAP to check below conditions - 
	- read employee salary from user and check if salary is greater than 5000 and less than 10,000
		-commision = 5% add
		-tax = 3% less
	-if salary is greater than 10,000
		-commision = 6% add
		-tax = 5% less
	-if user entering 0 or negative then message would not alloud
*/

import java.util.Scanner;

class Emp_salary
{
	public static void main(String [] args)
	{
		int salary,commision,tax;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter employee salary : ");
		salary = sc.nextInt();
		if(salary > 5000 && salary<10000)
		{
			commision = (salary * 5)/100;
			tax = (salary * 3)/100;
			salary = salary + commision;
			salary = salary - tax;
			System.out.println("Final salary range is 5000 to 10,000 : "+salary);
		}
		else if(salary >= 10000)
		{
			commision = (salary * 6)/100;
			tax = (salary * 5)/100;
			salary = salary + commision;
			salary = salary - tax;
			System.out.println("Final salary range is above 10,000 : "+salary);
		}
		else if(salary <= 0)
		{
			System.out.println("Not Allowed !");
		}
	}
}