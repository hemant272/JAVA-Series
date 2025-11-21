class Employee
{
	public int SalaryCalc(int salary)
	{
		return salary+100;
	}
}
class Account extends Employee
{
	@Override public int SalaryCalc(int salary)
	{
		return salary - 1000;
	}
	public static void main(String [] args)
	{
		Account em = new Account();
		int x = em.SalaryCalc(10000);
		System.out.println("Salary is :"+x);
	}
}