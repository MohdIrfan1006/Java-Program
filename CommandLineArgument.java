import java.math.BigInteger;

class CommandLineArgument
{
	public static void main(String args[])
	{
		 if(args.length < 3){   
            System.out.println("Please pass 3 numbers");
            return;
        }

        String s1 = args[0];
        String s2 = args[1];
        String s3 = args[2];

        BigInteger num1 = new BigInteger(s1);
        BigInteger num2 = new BigInteger(s2);
        BigInteger num3 = new BigInteger(s3);

        // largest number
        if(num1.compareTo(num2) > 0 && num1.compareTo(num3) > 0){
            System.out.println("Largest number is: " + num1);
        }
        else if(num2.compareTo(num1) > 0 && num2.compareTo(num3) > 0){
            System.out.println("Largest number is: " + num2);
        }
        else{
            System.out.println("Largest number is: " + num3);
        }

        // addition
        BigInteger c = num1.add(num2).add(num3);
        System.out.println("Addition is: " + c);
    }
	
}