package day63;

public class RunnbleDemoApp {

	public static void main(String[] args) {
		Perfect thread1=new Perfect(6);
		Prime thread2=new Prime(7);
		
		Thread tx1=new Thread(thread1);
		tx1.start();
		
		Thread tx2=new Thread(thread2);
		tx2.start();

	}

}
