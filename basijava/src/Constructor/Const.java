package Constructor;

public class Const {
	
	String line;
	Const(String name)
	{
		line=name;
		
	}
	public static void main(String[] args)
	{
		Const con=new Const("Thank you so much universe For this");
		System.out.println("The line is:"+con.line);
	}

}
