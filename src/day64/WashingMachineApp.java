package day64;

public class WashingMachineApp {

	public static void main(String[] args) throws InterruptedException {
		Soak t1=new Soak();
		Wash t2=new Wash();
		Dry t3=new Dry();
		
		
		Thread tx1=new Thread(t1);
		
		
		Thread tx2=new Thread(t2);
		
		
		Thread tx3=new Thread(t3);
		
		
		
		tx1.start();
		tx1.join(5000,5);
		tx2.start();
		tx2.join();
		tx3.start();
		

	}

}
