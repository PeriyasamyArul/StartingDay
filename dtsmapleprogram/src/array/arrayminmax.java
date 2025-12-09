package array;
import java.util.Scanner;
public class arrayminmax {
	public static void main(String[]args)
	{
          		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of your array");
		int size=sc.nextInt();
		int []q=new int[size];
		for(int k=0;k<size;k++)
		{
			
			
			
			
			q[k]=sc.nextInt();
		}
		int max=q[0];
		int min=q[0];
		for(int i=0;i<q.length;i++)
		{
			if(q[i]>max)
			{
				max=q[i];
			}
			if(q[i]<min)
			{
				min=q[i];
			}
		}
		System.out.println("THE MAXIMUM VALUE IN THE ARRAY IS"+max);
		System.out.println("THE MINIMUM VALUE IN THE ARRAY IS"+min);
		//System.out.println(q.length);
	}

}
