class Computer
{
	int keyboard,mouse,ram,rom,moniter,cpu;
	void computerdetail()
	{
		keyboard = 100;
		mouse = 30;
		ram = 40;
		rom = 20;
		moniter = 35;
		cpu = 35;
	}
	void printcomputerdetail()
	{
		System.out.println("keyboard is :"+keyboard);
		System.out.println("mouse is :"+mouse);
		System.out.println("ram is :"+ram);
		System.out.println("rom is :"+rom);
		System.out.println("moniter is :"+moniter);
		System.out.println("cpu is :"+cpu);
	}
}
class PlayComputer
{
	public static void main(String[] args)
	{
		Computer cc = new Computer();
		cc.computerdetail();
		cc.printcomputerdetail();
	}
}