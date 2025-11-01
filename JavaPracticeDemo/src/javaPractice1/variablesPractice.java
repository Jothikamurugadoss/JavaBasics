package javaPractice1;

public class variablesPractice {
	
	static int a=20;
	int b=40;
	static int c=30;
	int d=10;
	
	public static void add()
	{
		System.out.println(variablesPractice.c+new variablesPractice().b);
	}
	public static void sub()
	{
		int var1=15;
		int var2=25;
		System.out.println(var2-var1);
	}
	public void mul()
	{
		System.out.println(new variablesPractice().d*new variablesPractice().b);
	}
	public void div()
	{
		System.out.println(variablesPractice.c/new variablesPractice().d);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		variablesPractice.add();
		new variablesPractice().div();
		new variablesPractice().mul();
		variablesPractice.sub();
	}

}
