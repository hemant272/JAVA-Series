import MyLibrary.EmployeeData;
class EmployeeDetails
{
	public static void main(String [] args)
	{
		EmployeeData ed = new EmployeeData();
		int res = ed.CalculateEmployeeSalary();
		System.out.println("Employee Datails is : "+res);
	}
}