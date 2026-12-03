package day66;

public class Son extends Thread
{
	private Bank bank;
	public Son(Bank bank)
	{
		this.bank=bank;
	}

	
	@Override
	public void run() {
		bank.withdraw(10000);
	}
}

