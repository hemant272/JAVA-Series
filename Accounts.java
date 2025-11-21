// this is second example of passing  object as parameter

class Employee
{
	int id,salary,tax;
	String name;
}
class Accounts
{
	void SalaryProcess(Employee emp)
	{
		emp.id = 101;
		emp.name = "Hemant Gosavi";
		emp.salary = 47000;
		System.out.println("Employee Id is : "+emp.id);
		System.out.println("Employee name is : "+emp.name);
		System.out.println("Employee salary is : "+emp.salary);
	}
	void TaxProcess(Employee emp)
	{
		emp.tax = 400;
		System.out.println("Employee Tax is : "+emp.tax);
	}
	public static void main(String [] args)
	{
		Employee ee = new Employee();
		Accounts ac = new Accounts();
		ac.SalaryProcess(ee);
		ac.TaxProcess(ee);
	}
}