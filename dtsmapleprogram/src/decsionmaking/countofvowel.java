package decsionmaking;
import java.util.Scanner;
public class countofvowel {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your string : ");
		String str=sc.nextLine().toLowerCase();
		int vowels=0;
		int consonants=0;
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
		
		if(ch>='a'&&ch<='z')
		{
			switch(ch)
			{
			case 'a':
			case 'e':
			case 'i':
			case 'o':
			case 'u':
			vowels++;
			
			break;
			
			default:
				consonants++;
				
			}
		
			
		}
		
		
		}
		System.out.println(vowels+" : vowvel count");
		System.out.println(consonants+" : consonant count");
		
		
	}

}
