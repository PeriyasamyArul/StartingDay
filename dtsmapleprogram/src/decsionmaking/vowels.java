package decsionmaking;
import java.util.Scanner;
public class vowels {
public static void main(String[]args)
{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your character to check :");
	char letter=sc.nextLine().toLowerCase().charAt(0);
	if(letter>='a'&&letter<='z')
	{
		switch(letter)
		{
		case 'a':
		case 'e':
		case 'i':
		case 'o':
		case 'u':
			System.out.println(letter+" : your input character is vowvel");
			break;
			default :
				System.out.println(letter +" :IT is an connsonant");
		}
	}
		else
		{
			System.out.println("INVALID INPUT!!!!!!!!!");
		}
	}
	
}

