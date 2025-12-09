package array;
import java.util.Scanner;
public class sample2dimensional {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no.rows");
		int row=sc.nextInt();
		System.out.println("Enetr the no.coloumns");
		int col=sc.nextInt();
		int len[][]=new int[row][col];
		for(int i=0;i<len.length;i++)
		{
			for(int j=0;j<len[i].length;j++)
			{
				len[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<len.length;i++)
		{
			for(int j=0;j<len[i].length;j++)
			{
				System.out.print(len[i][j]+" ");
			}
			System.out.println(" ");
		}
		
	}

}
