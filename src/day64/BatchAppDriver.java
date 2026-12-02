package day64;

public class BatchAppDriver {

	public static void main(String[] args) {
		Batch1 thread1=new Batch1();
		Batch2 thread2=new Batch2();
		
		Thread tx=null;
		
		tx=new Thread(thread1);
		tx.start();
		tx=new Thread(thread2);
		tx.start();
		

	}

}
