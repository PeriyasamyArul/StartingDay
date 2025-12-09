package array;
//this program is used to find the element using linear search
import java.util.Scanner;
public class linearsearcharray {
	public static void main(String[]args)
	
	{
		int[]a= {23,34,56,36,67,34};
		boolean found=false;
		Scanner sc=new Scanner(System.in);
		int serchelement=sc.nextInt();
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==serchelement)
			{
				found=true;
						System.out.println(serchelement+ " your key element is found at position of "+i);
						break;
			}
			
		}
		if(!found)
		{
			System.out.println("Not Found");
		}
		
	}

}
