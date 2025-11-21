// Destructor

class DestructorEx
{
	int x;
	public static void main(String [] args)
	{
		DestructorEx obj = new DestructorEx();
		obj.x = 101;
		System.out.println("Value of x is : "+obj.x);
		obj=null;
		System.gc();
		System.out.println("Memory is noe Cleared !");
		// now check if object exists
		obj.x = 101;
		System.out.println("Value of x is : "+obj.x);
		
	}
}