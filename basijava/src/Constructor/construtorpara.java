package Constructor;

public class construtorpara {

	int xx;
	int yy;
	construtorpara(int x,int y)
	{
		xx=x;
		yy=y;
	}
	
	public static void main(String[] args)
	{
		construtorpara con=new construtorpara(5,5);
		System.out.println(con.xx);
		System.out.println(con.yy);
	}
}


