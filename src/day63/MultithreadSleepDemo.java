package day63;

public class MultithreadSleepDemo {

	public static void main(String[] args) {
		
		System.out.println(Thread.currentThread().getName());
		
		System.out.println("Main Priority " +Thread.currentThread().getPriority());
		
		Alpha1 thread1=new Alpha1("Alice");
		Beta1 thread2=new Beta1("Ben");
		
		thread1.start();
		thread2.start();
		System.out.println("Thread 1 old Priority " + thread1.getPriority());
		System.out.println("Thread 2 old Priority " + thread2.getPriority());
		
		thread1.setPriority(1);
		thread2.setPriority(10);
		
		System.out.println("Thread 1 new Priority " + thread1.getPriority());
		System.out.println("Thread 2 new Priority " + thread2.getPriority());

	}

}

//Priority_Min     1
//Priority_norm    5
//Priority_max     10