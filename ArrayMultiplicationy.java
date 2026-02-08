import java.util.Scanner;

class ArrayMultiplicationy {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
          int[][] A= new int[2][2];
          int[][] B= new int[2][2];
		  int[][] result= new int[2][2];
	 System.out.println("Enter the First 2x2 Matrix");
	for(int i=0;i<2;i++)
	{	
		for(int j=0;j<2;j++)
		{
			A[i][j]=sc.nextInt();
		}
	}
	System.out.println("Enter the Second 2x2 Matrix");
	for(int i=0;i<2;i++)
	{	
		for(int j=0;j<2;j++)
		{
			B[i][j]=sc.nextInt();
		}
	}
 	System.out.println("Multiplication is:" );
	for(int i=0;i<2;i++)
	{	
		for(int j=0;j<2;j++)
		{
			result[i][j]=A[i][j]*B[i][j];
		}
	}
	for(int i=0;i<2;i++)
	{	
		for(int j=0;j<2;j++)
		{
			System.out.println(result[i][j]+" ");
		}
		 System.out.println();
	}
       }
} 
