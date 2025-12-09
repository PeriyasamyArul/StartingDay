package array;
import java.util.Scanner;
public class binarysearch {
public static void main(String[]args)
{
	System.out.println("DEclare the size of your array");
	Scanner sc=new Scanner(System.in);
	int kin=sc.nextInt();
	
	int[]f=new int[kin];
	for(int l=0;l<kin;l++)
	{
		 f[l]=sc.nextInt();
		
	}
// to print hte elements get from the user
	/*System.out.println("you entered elements");
	for(int l=0;l<kin;l++)
	{
		System.out.println(f[l]);
	}*/
	System.out.println("THe element will be sorted in this phase");
	for(int i=0;i<f.length;i++)
	{
		for(int j=0;j<f.length-1;j++)
		{
			if(f[j]> wnat an onbuilt sort for an array
					f[j+1])
			{
				int temp=f[j];
				f[j]=f[j+1];
				f[j+1]=temp;
				
			}
		}
	
	}
	for(int kel:f)
	System.out.println(kel);
	
	/*for(int neek:f)
	{
		System.out.println(neek);
	}*/

	System.out.println("Enter your search key");
	int key=sc.nextInt();
	int low=0;
	int high=f.length-1;
	boolean found=false;
	while(low<=high)
	{
		int mid=(low+high)/2;
		if(f[mid]==key)
		{
			System.out.println(key+"Your key is found at position is "+mid);
			found=true;
			break;
			
		}
		else if(key<f[mid])
		{
			high=mid-1;
		}
		else
		{
			low=mid+1;
		}
	}
	if(!found)
	{
		System.out.println("KEY not found");
	}
	
}
}
