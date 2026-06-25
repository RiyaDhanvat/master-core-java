package basijava;

public class functions_with_parameters {
static void para1(String name,int age)
{
	System.out.println("The name is"+name);
	System.out.println("The age is:"+age);
	
}
static void para2(float fees,int clgid)
{
	System.out.println("The fees id"+fees);
	System.out.println("The clg id is:"+clgid);
}
public static void main(String[] args)
{
	para1("Riya",19);
	para2(220000.00f,101);
}

}
