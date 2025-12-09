package dtsamplepackage1;
import dtsamplepackage2.anotheraccess;
class access3 extends anotheraccess
{
	// it can be used in the same package any where and everywhere
	protected void method2()
	{
		System.out.println("I AM THE NEW PRIVATE");
	}
	// if we use protected that can be used in only in the same class only
	//protected void method2()
	{
		System.out.println("I AM THE NEW PRIVATE");
	}
	void method5()
	{
		System.out.println("NANTHANDA DEFAULTUUUU");
	}
}


public class access1 extends anotheraccess{
	//access specifiers using public and its sample programm
	public void method1()
	{
		System.out.println("I AM IN THE PACKAGE 1!");
	}
	//private access specifier it can be used inn the same class in the same package only
	private void method2()
	{
		System.out.println("I AM THE PRIVATE OK");
	}
	//it can be used in the same packahe anywhere and the everywhere
	protected void method3()
	{
		System.out.println("I AM THE PROTECTED ONE OK");
	}
	// default is also like an private 
	void method4()
	{
		System.out.println("I AM THE DEFAULT");
	}
	public static void main(String[]args)
	{
		access1 a1=new access1();
        access3 a3=new access3();

		//a1.method2();
		a1.method3();
		a1.method4();
		a1.run();
		a1.method2();
		a3.method5();
		
		
	}

}














