package javaPractice1;

public class MethodsPractice {
	
	public static void m1()
	{
		System.out.println("I am static method 1");
		new MethodsPractice().m4();
	}
	public static void m2()
	{
		System.out.println("I am static method 2");
		new MethodsPractice().m6();
	}
	public static void m3()
	{
		System.out.println("I am static method 3");
		new MethodsPractice().m5();
	}
	public void m4()
	{
		System.out.println("I am instance method 4");
		MethodsPractice.m2();
	}
	public void m5()
	{
		System.out.println("I am instance method 5");
		MethodsPractice.m1();
	}
	public void m6()
	{
		System.out.println("i am instance method 6");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MethodsPractice.m3();

	}

}
