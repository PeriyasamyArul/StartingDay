package array;

public class matrixmultiplication {

	public static void main(String[] args) {
		int a[][]= {{1,2},{3,4}};
		int b[][]= {{1,2},{3,4}};
		int result[][]= new int[2][2];
		if(a[0].length==b.length)
		{
			for(int i=0;i<a.length;i++)
			{
				for(int j=0;j<a[i].length;j++)
				{
					for(int k=0;k<a.length;k++)
					{
						result[i][j]+=a[i][k]*b[k][j];
						System.out.println("The output is ");
						System.out.println(result[i][j]);
					}
				}
			}
			System.out.println("Resultant Matrix");
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				System.out.print(result[i][j]+" ");
			}
			System.out.println(" ");
		}
		
		}
	}

}
