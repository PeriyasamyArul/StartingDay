package array;
// to find the even number and the odd number in the given array
public class evenoroddinarray {
	public static void main(String[]args) {
		int[]a= {23,44,56,74,77,27,44};
		int even=a[0];
		int odd=a[0];
		int count=0;
		int sount=0;
		int i=0;
		for( i=0;i<a.length;i++)
			
		{
			if(a[i]%2==0)
			{
				//System.out.println("THE EVEN NUMBERS ARE"+a[i]);
				count++;
			}
			if(a[i]%2==1)
			{
				//System.out.println("THE ODD NUMBERS ARE"+a[i]);
				sount++;
			}
		}
		//System.out.println("THE EVEN NUMBERS ARE"+a[i]);
		System.out.println("the even number is "+count );
		System.out.println("the odd nummber is"+sount);
	}
	
	

}
