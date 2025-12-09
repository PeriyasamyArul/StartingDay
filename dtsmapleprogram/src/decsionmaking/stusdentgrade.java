package decsionmaking;
import java.util.Scanner;
public class stusdentgrade {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		String choice;
		do{
		System.out.println("Enetr the subject1 mark   :");
		int subject1=sc.nextInt();
		System.out.println("Enetr the subject2 mark   :");
		int subject2=sc.nextInt();
		System.out.println("Enetr the subject3 mark   :");
		int subject3=sc.nextInt();
		double average=(subject1+subject2+subject3)/3;
		char grade;
		if(average>95)
		{
			grade='O';
		}
		else if(average>90)
		{
			grade='A';
		}
		else if(average>80&&average<90)
		{
			grade='B';
		}
		else if(average>70&&average<80)
		{
			grade='C';
		}
		else if(average>60&&average<70)
		{
			grade='D';
		}
		else if(average>50&&average<60)
		{
			grade='E';
		}
		else
		{
			grade='F';
		}
	switch(grade)
	{
   case 'O':
   System.out.println("REMARK :"+"EXCELLENT");
   break;
   case 'A':
	   System.out.println("REMARK :"+"VERY GOOD");
	   break;
   case 'B':
	   System.out.println("REMARK :"+" GOOD");
	   break;
   case 'C':
	   System.out.println("REMARK :"+"FAIR");
	   break;
   case 'D':
	   System.out.println("REMARK :"+"Average");
	   break;
   case 'E':
	   System.out.println("REMARK :"+"NORMAL");
	   break;
   case 'F':
	   System.out.println("REMARK :"+"NEED IMPROVEMENT");
	   break;
	   
	   default :
		   System.out.println("!INVALID ENTRY");
	}
		
	System.out.println("Do you want to continue/(YES or No)");
	sc.nextLine();
	choice=sc.nextLine().toLowerCase();
		}
		while(choice.equals("yes"));
		
		{
			System.out.println("Program ended");
		}
}

}
