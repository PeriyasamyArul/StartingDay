package array;
// this program is for to sort the array
public class bubblesortarray {

	public static void main(String[] args) {
	    int[]a= {23,44,12,45,56,74,31};
	    for(int i=0;i<a.length;i++)// this for an length 
	    {
	    	for(int j=0;j<a.length-1;j++)// this is for an to find the index of an given array.
	    	{
	    		if(a[j]>a[j+1])// this condition is used for to check the value is an ascending order or desending order
	    		{
	    			int temp=a[j];
	    			a[j]=a[j+1];
	    			a[j+1]=temp;
	    		}
	    	
	    	}
	    	}
	    for(int vel:a)
    	{
    		System.out.print(vel+" ");
    	}

	}

}
