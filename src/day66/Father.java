package day66;

public class Father extends Thread
{

	private Bank bank;
	public Father(Bank bank)
	{
		this.bank=bank;
	}
	
	@Override
	public void run() {
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		bank.deposit(15000);
	}
}
