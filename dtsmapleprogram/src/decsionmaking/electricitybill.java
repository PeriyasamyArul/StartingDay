package decsionmaking;
import java.util.Scanner;
public class electricitybill {
	public static void main(String []args)
	{
		
		Scanner sc=new Scanner(System.in);
		String choice;
		do
		{
			System.out.println("ENTER THE NO UNITS TO CALCULATE :");
			
		int units=sc.nextInt();
		double bill;
		if(units<100)
		{
			bill=units*1.5;
			System.out.println("The price of your current bill is"+bill);
		}
		else if(units>100)
		{
			bill=units*1.8;
			System.out.println("The price of your current bill is"+bill);
		}
		else if(units>100&&units<200)
		{
			bill=units*2;
			System.out.println("The price of your current bill is"+bill);
		}
		else if(units>200&&units<300)
		{
			bill=units*2.5;
			System.out.println("The price of your current bill is"+bill);
		}
		else if(units<500)
		{
			bill=units*3;
			System.out.println("The price of your current bill is"+bill);
		}
		else if(units>500)
		{
			bill=units*5;
			System.out.println("The price of your current bill is"+bill);
		}
		else
		{
			System.out.println("INVALID INPUT");
		}
		System.out.println("DO YOU WANT TO CALCULATE(YES/NO)");
		sc.nextLine();
		choice=sc.nextLine().toLowerCase();
		}
		while(choice.equals("yes"));
		
			System.out.println("program ended");
		
	}

}
