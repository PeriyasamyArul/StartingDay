package loops;
import java.util.Scanner;
public class reversenumber {
	public static void main(String[]args)
	
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number you want");
		int num=sc.nextInt();
		int i;
		int j;
		System.out.println("YOU ENTERD NUMBER IS");
		for( i=1;i<=num;i++)
		{
		
			System.out.print(i+" ");
			
		}
		
		System.out.println("THE REVERSED NUMBER IS");
			for( j=num-1;j>0;j--)
			{
				
				System.out.print(j+" ");
			}
		}
		}
	
		
	


