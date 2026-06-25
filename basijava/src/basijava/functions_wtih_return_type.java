package basijava;

public class functions_wtih_return_type {
	
	static int method(int x)
	{
		return 10+x;
	}
    
	static float put(float y)
	{
		return 5.5f+y;
		
	}
	
	public static void main(String[] args)
	{
		System.out.println("The sum of method one is+"+method(40));
		System.out.println("The sum of method two is:"+put(2.2f));
	}
}
