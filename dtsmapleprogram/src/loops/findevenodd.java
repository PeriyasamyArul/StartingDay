package loops;
import java.util.Scanner;
public class findevenodd {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the range of numberto check the even or odd :");
		int num=sc.nextInt();
		int even=0;
		int odd=0;
		for(int i=0;i<=num;i++)
		{
			//System.out.print(i);
			if(i%2==0)
			{
				
				even++;
			}
			else
			{
				odd++;
			}
		}
		System.out.println("the no.of even numbers are: "+even);
		System.out.println("The no.of odd numbers are: "+odd);
	}

}
