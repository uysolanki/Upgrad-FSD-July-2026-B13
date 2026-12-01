package day63;

public class Perfect implements Runnable{

	private int number;
	public Perfect(int n)
	{
		this.number=n;
	}
	
	@Override
	public void run() {
		System.out.println("Perfect thread name "+ Thread.currentThread().getName());
		int sum=0;
		for(int i=1;i<number;i++)
		{
			if(number%i==0)
				sum+=i;
		}
		
		if(number==sum)
			System.out.println("Perfect");
		else
			System.out.println("Not Perfect");
	}

}
