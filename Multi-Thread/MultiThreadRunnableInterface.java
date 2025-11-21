// Create thread using runnable interface
class MultiThreadRunnableInterface implements Runnable
{
	public void run()
	{
		System.out.println("That Thread is developed Using Runnable Interface");
	}
	public static void main(String[] args)
	{
		System.out.println("This is main Thread");
		MultiThreadRunnableInterface ob1 = new MultiThreadRunnableInterface();
		Thread td = new Thread(ob1);
		td.start();
	}
}