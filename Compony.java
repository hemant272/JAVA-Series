//WAP using Nested class to create componies and its various deptartments.

class Compony
{
	int EmpId = 101;
	String Name = "hemant Gosavi";
	int EmpSalary = 47000;
	class Accounts
	{
		void PrintInfo()
		{
			System.out.println("The information ralated to Accounts : ");
			System.out.println("Employee Salary is : "+EmpSalary);
			System.out.println("");
		}
	}
	class Tax
	{
		void PrintInfo()
		{
			int EmpTax = EmpSalary*10/100;
			EmpSalary = EmpSalary - EmpTax;
			System.out.println("The information ralated to TAX  : ");
			System.out.println("Employee Salary After Tax Deduction is : "+EmpSalary);
			System.out.println("");
		}
	}
	class Epf
	{
		void PrintInfo()
		{
			int Epf = EmpSalary*2/100;
			EmpSalary = EmpSalary-Epf;
			System.out.println("The Information Related to EPF : ");
			System.out.println("Employee Salary after the EPF Deduction : "+EmpSalary);
			System.out.println("");
		}
	}
	public static void main(String[] args)
	{
		Compony obj = new Compony();
		Compony.Accounts Ac = obj.new Accounts();
		Compony.Tax tx = obj.new Tax();
		Compony.Epf pf = obj.new Epf();
		
		Ac.PrintInfo();
		tx.PrintInfo();
		pf.PrintInfo();
		
	}
}