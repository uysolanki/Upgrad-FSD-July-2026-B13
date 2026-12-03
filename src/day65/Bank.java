package day65;

public class Bank {

	private double balance;
	
	public Bank(double balance)
	{
		this.balance=balance;
	}
	
	public double getBalance()
	{
		return this.balance;
	}
	
	public synchronized void withdraw(double withdrawAmount) 
	{
		if(withdrawAmount>getBalance())
		{
			System.out.println("Insufficeint funds");
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		this.balance-=withdrawAmount;
		System.out.println("Withdwal Successful , Current Balance "+getBalance());//10000
	}
	
	public synchronized void deposit(double depositAmount)
	{
		
		this.balance+=depositAmount;
		notify();
	}
	
}
