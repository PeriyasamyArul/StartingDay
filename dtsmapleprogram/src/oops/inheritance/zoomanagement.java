package oops.inheritance;
class animal
{
	String name;
	int age;
	void sound()
	{
		System.out.println("Animal Sound");
	}
}
class lion extends animal
{
	void printname(String name,int age)
	{
		System.out.println("Name "+name+"Age "+age);
	}
	void sound()
	{
		System.out.println("ROARRRRRRRRRRRR");
	}
}
class elephant extends animal
{ 
	void printname(String name,int age)
	{
		System.out.println("Name "+name+"Age "+age);
	}
 
	void sound()
	{
		System.out.println("ELEEEEEEEEEEEE");
	}
	
}
public class zoomanagement {
public static void main(String []args)
{
	animal a1=new animal();
	lion l1=new lion();
	l1.name="lussy";
	l1.age=12;
	l1.sound();
	l1.printname("lussy", 12);
	elephant e1=new elephant();
	e1.name="luna";
	e1.age=20;
	e1.sound();
	e1.printname("luna", 20);
}
}
