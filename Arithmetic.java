//Program to perform the arithmetical operations.
import java.util.Scanner;
public class Arithmetic
{
	public static void main(String args[])
	{
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the a & b Values:\n");
		a=sc.nextInt();
		b=sc.nextInt();
		System.out.println("Arithmetical Operations");
		c=a+b;
		System.out.println("Addition is="+c);
		c=a-b;
		System.out.println("Subtraction is="+c);
		c=a*b;
		System.out.println("Product is="+c);
		c=a/b;	
		
		System.out.println("Thank You!");
		System.out.println("Division is="+c);

	}
}