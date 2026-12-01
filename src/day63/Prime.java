package day63;

public class Prime implements Runnable {

	private int number;
	public Prime(int n)
	{
		this.number=n;
	}
	@Override
	public void run() {
		System.out.println("Prime thread name "+ Thread.currentThread().getName());
		int flag=0;
		for(int i=2;i<number;i++)
		{
			if(number%i==0)
			{
				flag=1;
				break;
			}
				
		}
		
		if(flag==0)
			System.out.println("Prime");
		else
			System.out.println("Not Prime");
		
	}

}
