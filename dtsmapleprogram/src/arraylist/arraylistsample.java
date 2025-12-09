package arraylist;
import java.util.ArrayList;
import java.util.Scanner;
public class arraylistsample {
public static void main(String[]args)
{// this is for an integer to be print and using add method and the get method to use arraylist
	/*ArrayList<Integer>age=new ArrayList<>();
	age.add(23);
	age.add(45);
	age.add(36);
	System.out.println(age);
	System.out.println(age.contains(23));
	System.out.println(age.indexOf(45));
	ArrayList<String> names=new ArrayList<>();
	names.add("ALEX");
	names.add("Ammu");
	names.add("MANI");
	names.add("FRANKLIN");
	names.add("LEO");
	names.add("KEVIN");
	names.add("NISHIKA");
	
//	System.out.println(names.get(3));// this line to get values from the index of 3 using the get method.
	//System.out.println(names.set(2,"ANTHONY MARY"));// this linee is used the set method to update the value with its index number.
	System.out.println(names);// to print all the values
	System.out.println("ARRAYLIST :"+names.remove(1));
	System.out.println(names.set(1,"Anthony mary"));
	System.out.println(names.add("Mani"));
	System.out.println(names);
	// set method is used for set the values on the correct index
	// get method is used for get the values from the correct index
	// add method is used for too add the values
	// remove method is used to remove the values in the array list
	// contains method is used to check wheter the number is located in the list or not 
	// indexOf method is used to check the index value of an data */
	Scanner sc=new Scanner(System.in);
	ArrayList<Integer>dot=new ArrayList<>();
	System.out.println("Enter the size of arrayylist :");
	int size=sc.nextInt();
	for(int i=0;i<size;i++)
	{
		dot.add(sc.nextInt());
	}
	for(int l=dot.size()-1;l>=0;l--)
	{
	System.out.println(dot.get(l));
	
	}
	System.out.println(dot);
	/*System.out.println("The Eneterd Elements Are :");
	for(int ven:dot)
	{
		
		System.out.println(ven);
	}*/
}
}
