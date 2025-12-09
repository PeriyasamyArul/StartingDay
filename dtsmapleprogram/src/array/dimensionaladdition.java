package array;
import java.util.Scanner;
public class dimensionaladdition {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of row for the first row");
		int row1=sc.nextInt();
		System.out.println("enter no coloumn for first coloumn");
		int col1=sc.nextInt();
		System.out.println("enter the number of row for the second row");
		int row2=sc.nextInt();
		System.out.println("enetr the no.coloumn for second row");
		int col2=sc.nextInt();
		
		if(row1==row2&&col1==col2)
		{
			int a[][]=new int[row1][col1];
			int b[][]=new int[row2][col2];
			int c[][]=new int[row2][col2];
			System.out.println("enter the first matrix");
		for(int i=0;i<row1;i++)//row =2;0<2
		{
			for(int j=0;j<col1;j++)//col=2;0<2,1<2
			{
				a[i][j]=sc.nextInt();
				//System.out.print(a[i][j]+" ");
			} 
			//System.out.println(" ");
			
		}
		for(int i=0;i<a.length;i++)//row =2;0<2
		{
			for(int j=0;j<a[i].length;j++)//col=2;0<2,1<2
			{
				
				System.out.print(a[i][j]+" ");
			} 
			System.out.println(" ");
			
		}
		System.out.println("Enetr the element for the second matrix");
		for(int i=0;i<b.length;i++)
		{
			for(int j=0;j<b[i].length;j++)
			{
				b[i][j]=sc.nextInt();
				
			}
			
		}
		for(int i=0;i<b.length;i++)//row =2;0<2
		{
			for(int j=0;j<b[i].length;j++)//col=2;0<2,1<2
			{
				
				System.out.print(b[i][j]+" ");
			} 
			System.out.println(" ");
			
		}
		System.out.println("Resultant Matrix are");
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				c[i][j]=a[i][j]+b[i][j];
				
				
			}
		}
			
			
			
		
		for(int k=0;k<a.length;k++)
		{
			for(int n=0;n<a[k].length;n++)
			{
				System.out.print(c[k][n]+" ");
				
				
				
			}
			
			System.out.println(" ");
		}
			
		
		
		
		}
		else
		{
			System.out.println("your order matrices will be must same");
		}
		
		
	}
	

}
