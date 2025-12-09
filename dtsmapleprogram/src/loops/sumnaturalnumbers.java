package loops;
import java.util.Scanner;
// this program can used to find the how numbers are entered and sum the values and to find the total number count.
public class sumnaturalnumbers {
public static void main(String[]args)
{
	Scanner sc=new Scanner(System.in);
	int num=sc.nextInt();
	int sum=0;
	int count=0;
	for(int i=0;i<num;i++)
	{
		System.out.print(i+" ");
		sum+=i;
		
		count ++;
		
	}
	System.out.println("the sum of the enter number is"+sum);
	System.out.println("The total number you enterd is"+count);
}
}
