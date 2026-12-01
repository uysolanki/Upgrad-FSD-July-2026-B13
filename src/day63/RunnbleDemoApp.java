package day63;

public class RunnbleDemoApp {

	public static void main(String[] args) {
		Perfect thread1=new Perfect(16);
		Prime thread2=new Prime(27);
		
		
		
		Thread tx1=new Thread(thread1,"fullstack");
		tx1.start();
		
		Thread tx2=new Thread(thread2,"javareact");
		tx2.start();

	}

}
