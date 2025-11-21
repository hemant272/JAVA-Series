/* WAP to seperate integer and float value from given numbers */

class intFloat{
	public static void main(String [] args){
		float x = 4.5f;
		int y = (int)x;
		System.out.println("x = "+x);
		System.out.println("y = "+y);
		
		float diff = x -y;
		System.out.println("Difference is "+diff);
	}
}