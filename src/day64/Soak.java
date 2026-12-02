package day64;

public class Soak implements Runnable {

	@Override
	public void run() {
		for(int i=1;i<=25;i++)
		{
			System.out.println("SOAK "+i);
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}

}
