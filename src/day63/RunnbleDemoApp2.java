package day63;

public class RunnbleDemoApp2 {

	public static void main(String[] args) {
		Perfect thread1=new Perfect(16);
		Prime thread2=new Prime(27);
		
		
		Thread tx1=null;
		tx1=new Thread(thread1,"fullstack");
		tx1.start();
		
		tx1=new Thread(thread2,"javareact");
		tx1.start();

	}

}
