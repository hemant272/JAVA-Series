class Employee
{
	int id = 101;
	public String name = "Hemant Gosavi";
	private int salary = 20000;
}
class AccessSpecifiers
{
	public static void main(String [] args)
	{
		Employee obj = new Employee();
		System.out.println("Variable with Default Access specifier : "+obj.id);
		System.out.println("Variable with public Access specifier : "+obj.name);
		//System.out.println("Variable with private Access specifier "+obj.salary);
	}
}