/**
 * File: CS106A_InterestRates.java
 * ----------------------------
 * This Java program calculates the balance of an account 
 * after one year given the interest rate and principal.
 * 
 * final balance formulas:
 * newPrincipal = principal + ((annualRate / 100) * principal); //this is yr 1
 * newPrincipal += ((annualRate / 100) * newPrincipal //this is anything > yr 1
 */

import acm.program.*;

public class CS106A_InterestRates extends ConsoleProgram
{	
	public String introMsg = "Interest rate calculation program. Calculates after one year.";
	public double principal;
	public double newPrincipal;
	public double annualRate;
	public int timeElapsed = 1;
	
	public void run()
	{ 
		promptUser();
		calculateAndDisplayInterestRates();
		println("donezo");
	}
	
	
	public void promptUser()
	{
		println(introMsg);
		principal = readDouble("Enter staring balance: ");
		annualRate = readDouble("Enter annual interest rate: ");
	}
	
	
	public void calculateAndDisplayInterestRates()
	{
		println("using new format code");
		newPrincipal = principal + ((annualRate / 100) * principal); //this is yr 1
		for(int i = 1; i <= timeElapsed; i++) {
			if (i > 1) { newPrincipal += ((annualRate / 100) * newPrincipal); }
			println("Balance after " + i + " year" + (i == 1 ? "" : "s") + " = " + newPrincipal);
		}
	}
}