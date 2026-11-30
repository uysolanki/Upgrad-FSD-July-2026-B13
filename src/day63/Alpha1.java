package day63;

public class Alpha1 extends Thread {
	
	
	public Alpha1(String threadName)
	{
		super(threadName);
	}
	
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		for(int i=1;i<=1000;i++)
		{
			System.out.println(i);
			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}
