package basijava;

public class functions_return_type {

	static  int sum( int a,int  b)
	{
		return a+b;
	}
	static float sum1(float a,float b)
	{
		return a+b;
	}
	
	public static void main(String[] args) {
		sum(2,2);
		System.out.println("The sum is"+sum(5,5));
		
		sum1(5.5f,5.5f);
		System.out.println("The sum is"+sum1(5.5f,5.5f));
	}
}
