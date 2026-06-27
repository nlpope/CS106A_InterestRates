/**
 * File: CS106A_InterestRates.java
 * ----------------------------
 * This Java program calculates the balance of an account 
 * after one year given the interest rate and principal.
 * 
 * final balance formula:
 * ((interest Amount [percentage] * Principal [starting balance]) + Principal) * Time Elapsed
 * 
 * Principal * (1 + ((interest rate/100)/ 1))^(1*time elapsed)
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
		newPrincipal = principal + ((annualRate / 100) * principal); //this is yr 1
		for(int i = 1; i <= timeElapsed; i++) {
			if (i > 1) { newPrincipal += ((annualRate / 100) * newPrincipal); }
			if (i == 1) { println("Balance after 1 year = " + newPrincipal); }
			else { println("Balance after " + i + " years = " + newPrincipal);}
		}
	}
}