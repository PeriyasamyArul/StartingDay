package abstractsample;
abstract class subject
{
	abstract void eng();
	abstract void tam();
	abstract void math();
	void science()
	{
		System.out.println("I am the science");
	}
}
public class sample extends subject {
	void eng()
	{
		System.out.println("I am the english");
	}
	void tam()
	{
		System.out.println("I am the TAMIL");
	}void math()
	{
		System.out.println("I am the Maths");
	}
	void social()
	{
		System.out.println("I am the social");
	}
	public static void main(String args[])
	{
		sample s1=new sample();
		s1.eng();
		s1.tam();
		s1.math();
		s1.science();
		s1.social();
	}

}
