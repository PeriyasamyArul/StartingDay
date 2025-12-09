package operators;
import java.util.Scanner;
public class allinone {
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("Arithmetic operators");
		System.out.println("Adition"+(a+b));
		System.out.println("Subtraction"+(a-b));
		System.out.println("Division"+(a/b));
		System.out.println("Multiplication"+(a*b));
		System.out.println("Division"+(a%b));
		System.out.println("relational operator");
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		System.out.println(a==b);
		System.out.println(a!=b);
		System.out.println("Assignment operator");
		int x=a;
		System.out.println(x+=b);
		System.out.println(x*=b);
		System.out.println(x-=b);
		System.out.println("Logical operator");
		System.out.println(a>b &&b<a);
		System.out.println(a>b||b<a);
		System.out.println(!(a!=b));
		
		
	}

}
