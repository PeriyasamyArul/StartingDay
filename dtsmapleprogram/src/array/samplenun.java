package array;
import java.util.Arrays;
import java.util.Scanner;

public class samplenun {
	public static  void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size=sc.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<size;i++)
		{
			arr[i]=sc.nextInt();
			
		}
		int max=size-1;
		for(int i=size-2;i>0;i--)
		{
			if(arr[i]>max)
			{
				max=arr[i];
				System.out.println(max);
			}
		}
	}

}
