package Constructor;

public class cons2 {

	
	int x;
	int y;
	int add ;
	public cons2()
	{
		x=5;
		y=5;
		add=x+y;
	}
	public static void main(String[] args)
	{
		cons2 cc=new cons2();
		System.out.println("First number is:"+cc.x);
		System.out.println("Second number is:"+cc.y);
		System.out.println("The addition is the :"+cc.add);
	}
	
}
