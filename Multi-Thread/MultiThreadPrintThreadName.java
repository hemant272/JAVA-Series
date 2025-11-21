// Print thread name
class MultiThreadPrintThreadName implements Runnable
{
	public void run()
	{
		System.out.println("That Thread is developed Using Runnable Interface");
		System.out.println(Thread.currentThread().getName());
		for(int i=0;i<=10; i++)
		{
			System.out.println("i is : "+ i);
		}
	}
	public static void main(String[] args)
	{
		try
		{
			System.out.println("This is main Thread");
			MultiThreadPrintThreadName ob1 = new MultiThreadPrintThreadName();
			MultiThreadPrintThreadName ob2 = new MultiThreadPrintThreadName();
			Thread td1 = new Thread(ob1);
			Thread td2 = new Thread(ob2);
			td1.start();
			Thread.sleep(1000);
			td2.start();
		}
		catch(InterruptedException ex)
		{
			System.out.println("Cought InterruptedException");
		}
	}
}