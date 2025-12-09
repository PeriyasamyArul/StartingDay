package array; 
// this program is used to check the duplicates in the given array
import java.util.Scanner;
public class samenumberinarray {
	public static void main(String[]args)
	{
	Scanner sc=new Scanner(System.in);
	boolean found=false;
	int len=sc.nextInt();
	int[]k=new int[len];
	for(int i=0;i<len;i++)
	{
		k[i]=sc.nextInt();
	}
	for(int v=0;v<k.length;v++)
	{
		for(int j=v+1;j<k.length;j++)
		{
		
			if(k[v]==k[j])
			{
				System.out.println("unique code is found"+k[v]);
				found =true;
				break;
				
			}
		}
	}
	if(!found)
	{
		System.out.println("No unique element found");
	}
}}
