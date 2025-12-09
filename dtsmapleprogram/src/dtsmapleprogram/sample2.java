package dtsmapleprogram;
// this program totally tells about the methods and with return and without return and  with argument and without argument 
public class sample2 {
	// the method without any return and without argument
	private String name;
	private int age;
	void greet()
	{
		System.out.println("WELCOME");
	}
	// this method with argument and no return type
	void details(String name,int age)
	{
		//String lil="Gill";
		System.out.println("Name"+name+ "Age" + age);
	}
	// this method without argument and  with return type
	public String  country()
	{
		String lil="Gill";
		return lil;
	}
	// this method with argument and with return type
	int dob(int currentage ,int currentyear)
	{
		return currentage- currentyear;
	}
	// this method with argument and no return type
	void add(int a,int b)
	
	{
	int c=a+b;
	System.out.println("RESULT -"+c);
	}
	// this method with argument and with  return type
	String sol(String k,String v,String m)
	{
		String i=k+v+m;
		System.out.println("READED"+i);
		return i;
	}
	//using an getter and setter method
	// setter method for thhe name
	public void employeedetails(String nname)
	{
      name=nname;
	}
	// getter name for the method
	public String getname()
	{
		return name;
	}
	//setter name for the method
	public void setage(int ages)
	
	{
		age=ages;
	}
	//getter method for the method
	public int getage()
	{
	return age;
	}
	// main class
	public static void main(String[]args)
	{
	sample2 m1=new sample2();
	
	m1.greet();
	m1.details("Franklin", 20);
	String cotry=m1.country();
	System.out.println(cotry);
	int birth=m1.dob(18, 2025);
	System.out.println(birth);
	m1.add(34, 23);
	m1.sol("e", "e", "l");
	m1.employeedetails("PERIYASAMY");
	//String ven=name;
	m1.setage(20);
	System.out.println("EMPLOYEE NAME : " + m1.getname());
	System.out.println("EMPLOYEE AGE : " + m1.getage());
	
	
	}
	
}
