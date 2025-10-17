package org.bank;

public class AxisBank extends BankInfo 
{
	@Override
	public void deposit() 
	{
		System.out.println("Deposit interst is 15%");
	}
	public static void main(String[] args) 
	{
		AxisBank ab = new AxisBank();
		ab.deposit();			
	}

}
