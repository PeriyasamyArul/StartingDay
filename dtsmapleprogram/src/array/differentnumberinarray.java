package array;
import java.util.Scanner;
public class differentnumberinarray {
	public static void main(String[]args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the size of an array");
		boolean found=false;
		int leo=sc.nextInt();
		int[]a=new int[leo];
		int i=0;
		for(i=0;i<leo;i++)
		{
			a[i]=sc.nextInt();
		}
		
		for(int k=0;k<a.length;k++)
		{
			for(int j=k+1;j<a.length;j++)
			{
				if(k!=j&&a[k]==a[j])
				{
					//System.out.println("unique element is found "+a[k]);
					found = false;
					break;
				}
			}
		}
		if(!found)
		{
			System.out.println("different elements are "+a[i]);
		}
		
	}

}
