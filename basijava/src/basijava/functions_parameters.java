package basijava;

public class functions_parameters {
	
	static void sum1(int a,int b)
	{
		System.out.println("Sum is the "+ (a+b));
	
	}
	
	static void sum2(float a,float b)
	{
		System.out.println("Sum is the:"+(a+b));
	}
	
	public static void main(String[] args)
	{
		sum1(5,5);
		System.out.println("sum1");
		sum2(4.4f,4.4f);
		System.out.println("sum2");
		System.out.println("This is the sum of the all the prameters in the classs are here to done with some in the proper way thae");
	}

}
