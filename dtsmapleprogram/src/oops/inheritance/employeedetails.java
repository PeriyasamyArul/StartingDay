package oops.inheritance;
import java.util.Scanner;

class employee
{
	String name;
	int id;
	Double salary;
	void getinput(Scanner sc)
	{
		System.out.println("ENTER YOUR DETAILS");
		name=sc.nextLine();
		System.out.println("NAME : "+name);
		sc.nextLine();
		System.out.println("ENTER EMPLOYEE ID : ");
		id=sc.nextInt();
		System.out.println("EMLOYEE ID : "+id);
		System.out.println("ENTER EMPLOYEE SALARY : ");
		salary=sc.nextDouble();
		System.out.println("SALARY: "+salary);
		
	}
	void display()
	{
		System.out.println("NAME : "+name);
		System.out.println("EMLOYEE ID : "+id);
		System.out.println("SALARY: "+salary);
	}
}
class manager extends employee
{
	int age;
	String address;
	String email;
	String department;
	void getinput(Scanner sc)
	{
		super.getinput(sc);
		System.out.println("ENTER EMPLOYEE AGE : ");
		age=sc.nextInt();
		sc.nextLine();
		System.out.println("ENTER EMPLOYEE ADDRESS : ");
		address=sc.nextLine();
		System.out.println("ENTER EMPLOYEE E-MAIL: ");
		email=sc.nextLine();
		System.out.println("ENTER EMPLOYEE DEPARTMENT : ");
		department=sc.nextLine();
	}
	void display()
	{
		System.out.println("NAME : "+name);
		System.out.println("EMLOYEE ID : "+id);
		System.out.println("SALARY: "+salary);
		System.out.println("AGE: "+age);
		System.out.println("ADDRESS : "+address);
		System.out.println("EMAIL : "+email);
		System.out.println("DEPARTMENT : "+department);
	}
	
}
public class employeedetails {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
	System.out.println("how many data you enter");
		int num=sc.nextInt();
		manager []a=new manager[num];
		for(int i=0;i<num;i++)
		{
			System.out.println("ENTER HOW MUCH EMPLOYEE DETAILS TO ENTER :"+(i+1)+"------");
			
			a[i]=new manager();
			a[i].getinput(sc);
			System.out.println(" THE MANAGER DETAILS ENETRED");
			
		}
		for(int j=0;j<=num;j++)
		{
			a[j].display();
		}
		
		
	}

}
