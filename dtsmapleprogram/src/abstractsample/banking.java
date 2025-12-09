package abstractsample;
import java.util.Scanner;

abstract class intrest
{
	abstract void vatti();
	void showbalance()
	{
		System.out.println("500");
	}
}
public class banking extends intrest {
	Scanner sc=new Scanner(System.in);
	
	void vatti()
	{
		System.out.println("Enter the amount");
		int n=sc.nextInt();
		System.out.println("Enter the rate of intrest");
		int rate=sc.nextInt();
		System.out.println("Enter the rate of duration");
		int duration=sc.nextInt();
		
		System.out.println("the intrest rate is "+n*rate*duration/100);
		
	}
	public static void main(String args[])
	{
		banking b1=new banking();
		b1.vatti();
	}
	

}
