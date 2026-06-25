package Constructor;

public class paramete {

	int num;
	String name;
	paramete(int no,String naam)
	{
		num=no;
		name=naam;
	}
	public static void main(String[] args)
	{
		paramete para=new paramete(5555,"Riya");
		System.out.println("The  is:"+para.num);
		System.out.println("The Name is the:"+para.name);
		
	}
}
