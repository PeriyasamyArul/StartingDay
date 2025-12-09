package arraylist;
import java.util.Scanner;
import java.util.ArrayList;
public class reverseanarraylist {
public static void main(String[]args)
{
	Scanner sc=new Scanner(System.in);
	System.out.println("enter your elements that will be  the size of an arraylist");
	int l=sc.nextInt();
	ArrayList<Integer>lol=new ArrayList<>();
	for(int i=0;i<l;i++)
	{
		lol.add(sc.nextInt());
	}
	for(int k=lol.size()-1;k>=0;k--)
	{
		System.out.print(lol.get(k));
	}
	/*for(int vel:lol)
	{
		System.out.println(vel);
	}*/
	}
}
