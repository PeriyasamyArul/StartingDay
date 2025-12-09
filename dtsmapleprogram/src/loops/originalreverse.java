package loops;
import java.util.Scanner;
public class originalreverse {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int lol=0;
		while(num!=0)
		{
			int ven=num%10;
			lol=lol*10+ven;
			num=num/10;
			System.out.print(ven);
		}
	}
	

}
