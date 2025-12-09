package oops.inheritance;
// some error ocurr in this program
import java.util.Scanner;
class employe
{
	String name;
	int id;
	double salary;
	void get(Scanner sc)
	{
		System.out.println("Enter your name :");
		name=sc.nextLine();
		System.out.println("Name "+name);
		sc.nextLine();
		System.out.println("Enter your id :");
		id=sc.nextInt();
		System.out.println("ID "+id);
		System.out.println("Enter your salary :");
		salary=sc.nextInt();
		System.out.println("Salary : "+salary);
	}
	void display()
	{
		System.out.println("Name "+name);
		System.out.println("ID "+id);
		System.out.println("Salary : "+salary);
	}
}
class managers extends employe
{
	int age;
	String department;
	void get(Scanner sc)
	{
		super.get(sc);
		System.out.println("Enter your age");
		age=sc.nextInt();
		System.out.println("AGE :"+age);
		sc.nextLine();
		System.out.println("ENter your Department");
		department=sc.nextLine();
		System.out.println("DEPARTMENT :"+department);
		
	}
	void display()
	
	{
		super.display();
		System.out.println("AGE :"+age);
		System.out.println("DEPARTMENT :"+department);
	}
	
}
public class managerdetails {
public static void main(String []args)
{
	Scanner sc=new Scanner(System.in);
	System.out.println("How many Data you want to enter");
	int num=sc.nextInt();
	managers []d=new managers[num];
	for(int i=0;i<=num;i++)
	{
		d[i]=new managers();
		d[i].get(sc);
		
	
	System.out.println("The entred details are: ");
	for(int j=i;j<=num;j++)
	{
		d[j].display();
	
	
	
	System.out.println("TO check the HR and THE salary >50000");
	for(int k=i;k<num;k++)
	{
		if (d[k].department.equalsIgnoreCase("HR")&&d[i].salary>50000)
		{
			d[k].display();
		}

	}
	}}
	
}
}
