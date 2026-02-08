import java.math.BigInteger;
import java.util.Scanner;
class BigInt
{
	public static void main(String args[])
	{
		String s1,s2;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first BigInteger");
		s1=sc.next();
		System.out.println("Enter Second BigInteger");
		s2=sc.next();
		BigInteger b1=new BigInteger(s1);
		BigInteger b2=new BigInteger(s2);
		BigInteger result;
		
		result=b1.add(b2);
		System.out.println("Addition is="+result);
		
		result=b1.subtract(b2);
		System.out.println("Addition is="+result);
		/*
		+ add()
		- subtract()
		* multiply()
		/ divide()
		% reminder()
		*/
		
	}
}