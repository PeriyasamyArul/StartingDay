package staticsample;

public class staticexample {
	static
	{
		System.out.println("THE DETAILS OF THE STUDENT AND COLLEGE");
	}
	String name;
	static  String college;
	void display()
	{
		System.out.println("Name  "+ name);
		System.out.println("College "+college);
		
	}
	static void address()
	{
	System.out.println("AVADI_POONAMALLE HIGHWAYS ,THIRUVERKADU CHENNAI 600005");	
	}
	public static void main(String args[])
	{
		staticexample s1=new staticexample();
		s1.name="samy";
		staticexample.college="S.A.Engineering college";
		s1.display();
		staticexample.address();
		staticexample s2=new staticexample();
		s2.name="Franklin";
		staticexample.college="VIT";
		s2.display();
		staticexample.address();
	}

}
// the static keyword is used to acess the class without using the object.