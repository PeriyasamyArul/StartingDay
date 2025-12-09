package implementssample;

public interface interfaces11 {
	void add();
	void sub();
	void mul();

}
interface interfaces2
{
	void div();
	void mod();
}
class calci implements interfaces11,interfaces2
{
	public void add()
	{
		System.out.println("Nan thanda addition");
	}
	public void sub()
	{
		System.out.println("Nan thanda subtraction");
	}
	public void mul()
	{
		System.out.println("Nan thanda Multiplication");
	}
	public void div()
	{
		System.out.println("Nan thanda Divison");
	}
	public void mod()
	{
		System.out.println("Nan thanda modulooo");
	}
	public static void main(String args[])
	{
		calci c1=new calci();
		c1.add();
		c1.sub();
		c1.mul();
		c1.div();
		c1.mod();
	}
	
}
/*In Java, abstraction means hiding internal implementation and showing only the required functionality. We can achieve it using abstract classes and interfaces.
An abstract class can have both implemented and unimplemented methods, while an interface is used to define a strict contract with only method declarations.
If I want to share common behavior with flexibility, I use abstract class.
If I want to enforce a set of rules across classes, I use interface.*/

