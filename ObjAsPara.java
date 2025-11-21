class grocery
{
	int vegetables, fruits;
}
class ObjAsPara
{
	void buy(grocery g)
	{
		g.vegetables = 100;
		System.out.println("purchased Grocery : "+ g.vegetables);
	}
	public static void main(String [] args)
	{
		ObjAsPara obj = new ObjAsPara();
		grocery cd = new grocery();
		obj.buy(cd);
	}
}