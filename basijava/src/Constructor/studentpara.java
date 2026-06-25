package Constructor;

public class studentpara {

	int stdrollnum;
	int enrollnum;
	String clgname;
	String stuname;
	String branch;
	
	studentpara(int a,int b,String c,String d,String e)
	{
		stdrollnum=a;
		enrollnum=b;
		clgname=c;
		stuname=d;
		branch=e;
	}
	public static void main(String[] args)
	{
		studentpara st=new studentpara(21,236139,"MMANTC","Riya Dhanvat","Computer ENgineerinng");
		System.out.println("---------Here is the info about the Srudent using Constrator------------");
		System.out.println("The Roll no is:"+st.stdrollnum);
		System.out.println("The enrollment no is:"+st.enrollnum);
		System.out.println("The clgname is the :"+st.clgname);
		System.out.println("he Branch Name is the :"+st.branch);
		System.out.println("The Student Name is the:"+st.stuname);
		
		System.out.println("This is the whole inof of the clg Student using the StudenPara");
	}

}
