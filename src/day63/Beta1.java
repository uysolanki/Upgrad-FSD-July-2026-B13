package day63;

public class Beta1 extends Thread {
	
	
	public Beta1(String threadName)
	{
		super(threadName);
	}
	
@Override
public void run() {
	System.out.println(Thread.currentThread().getName());
	for(int i=1001;i<=2000;i++)	
	{
		System.out.println("\t\t" +i);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
}
