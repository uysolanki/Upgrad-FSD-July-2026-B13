package day66;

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
	
	public synchronized void withdraw(double withrawAmount)
	{
		if(withrawAmount>getBalance())
		{
			System.out.println("Current Balance is "+getBalance());
			System.out.println("Unable to withdraw "+withrawAmount);
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		 balance-=withrawAmount;
		 System.out.println("Withdraw successfull ");
		 System.out.println("Current Balance is "+getBalance());
	}
	
	public synchronized void deposit(double depositAmount)
	{
		 balance+=depositAmount;
		 if(getBalance()>10000)
		 notify();
	}

}
