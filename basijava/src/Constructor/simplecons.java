package Constructor;

public class simplecons {

	int x;
	public simplecons()
	{
	  x=5;
	}
	public static void main(String[] args)
	{
		simplecons con=new simplecons();
		System.out.println(con.x);
	}
}
