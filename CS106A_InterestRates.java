/**
 * File: CS106A_InterestRates.java
 * ----------------------------
 * This Java program calculates the balance of an account 
 * after one year given the interest rate and principal.
 * 
 * interest rate formula:
 * ((interest Amount [percentage] * Principal [starting balance]) + Principal) * Time Elapsed
 */

import acm.program.*;

public class CS106A_InterestRates extends ConsoleProgram
{	
	public static String introMsg = "Interest rate calculation program. Calculates after one year.";
	public static int timeElapsed = 1;
	//testing static absence - just try to print it
	public double balanceAfterOneYear;
	
	public void run()
	{ 
		promptUser();
		displayInterestRate();
	}
	
	
	public void promptUser()
	{
		println(introMsg);
		double principal = readDouble("Enter staring balance: ");
		double annualRate = readDouble("Enter annual interest rate: ");
		
		balanceAfterOneYear = (((annualRate / 100) * principal) + principal) * timeElapsed;
	}
	
	
	public void displayInterestRate()
	{
		println("Balance after one year = " + balanceAfterOneYear);
	}
}