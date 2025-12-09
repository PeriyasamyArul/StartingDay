package loops;
import java.util.Scanner;
public class tables {
public static void main(String[]args)
{
	Scanner sc=new Scanner(System.in );
	System.out.println("Enter the number of table you want");
	int num=sc.nextInt();
	System.out.println("Enetr the range of your table");
	int ran=sc.nextInt();
	for(int i=1;i<=ran;i++)
	{
		System.out.println(num+ " X "+i+" = "+(num*i));
	}
}
}
