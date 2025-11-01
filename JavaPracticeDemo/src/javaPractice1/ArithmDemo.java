package javaPractice1;

public class ArithmDemo {
	
	static int a=15;
	static int b=0;
	
	public static void div()
	{
		try
		{
		int d=a/b;
		
		System.out.println(d);
	}
	
	catch(ArithmeticException e)
	{
		System.out.println("given number should not be zero");
	}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArithmDemo.div();
		
		//try()
//		{
//			System.out.println("Given value is not executable");
//		}
//		catch()
//		{
//			System.out.println("Check the code");
//		}
//		finally
//		{
//			System.out.println("I am always executable");
//		}

	}

}
