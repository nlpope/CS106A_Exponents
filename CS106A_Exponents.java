/**
 * File: CS106A_Exponents.java
 * ----------------------------
 * This Java program calculates the value of 
 * an integer raised to a certain power.
 */

import acm.program.*;

public class CS106A_Exponents extends ConsoleProgram
{	
	public void run()
	{ 		
		int num1 = readInt("enter base: ");
		int num2 = readInt("enter exponent: ");
		
		for (int i = 0; i <= num2; i++){
			int result = raiseIntToPower(num1, i);
			println(num1 + " rasied to the power of " + i + " is: " + result);
		}
	}
	
	
	private int raiseIntToPower(int n, int k)
	{
		int originalN = n;
		for (int i = 0; i <= k; i++){
			if (i == 0) { n = 1; }
			else if (i == 1) { n = originalN; }
			else { n *= originalN; } 
		}
		
		return n;
	}
}