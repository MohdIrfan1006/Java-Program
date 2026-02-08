import java.util.Scanner;

class ArrayAddition {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
          int[][] A= new int[2][2];
          int[][] B= new int[2][2];
		  int[][] result= new int[2][2];
	 System.out.println("Enter the First Array:");
	for(int i=0;i<2;i++)   //row
	{	
		for(int j=0;j<2;j++)    //coloum
		{
			A[i][j]=sc.nextInt();
		}
	}
	System.out.println("Enter the Second Array:");
	for(int i=0;i<2;i++)     //row
	{	
		for(int j=0;j<2;j++)    //coloum
		{
			B[i][j]=sc.nextInt();
		}
	} 
 	System.out.println("Addition is:" );
	for(int i=0;i<2;i++)
	{	
		for(int j=0;j<2;j++)
		{
			result[i][j]=A[i][j]+B[i][j];
		}
	}
	for(int i=0;i<2;i++)
	{	
		for(int j=0;j<2;j++)
		{
			System.out.print(result[i][j] + " ");
		}
		 System.out.println();
	}
       }
} 
