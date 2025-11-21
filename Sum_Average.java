/* WAP to sum or Average of Five numbers */

class Sum_Average{
	public static void main(String [] x){
		int sum;
		float avg;
		int a=2,b=3,c=4,d=5,e=6;
		
		sum = a+b+c+d+e;
		avg = sum/5;
		
		System.out.println("Sum is :"+ sum);
		System.out.println("Average is : "+avg);
	}
}