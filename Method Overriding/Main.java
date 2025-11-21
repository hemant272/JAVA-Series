class Animal
{
	public void Move()
	{
		System.out.println("Animal is Moving");
	}
	public void Eat()
	{
		System.out.println("Animal is Eating");
	}
}

class Dog extends Animal
{
	@Override
	public void Move()
	{
		System.out.println("Dog is Moving");
	}
	public void Bark()
	{
		System.out.println("Dog is Barking");
	}
}

class Main
{
	public static void main(String [] args)
	{
		Dog d = new Animal();
		d.Move();
		d.Eat();
		d.Bark();
	}
}