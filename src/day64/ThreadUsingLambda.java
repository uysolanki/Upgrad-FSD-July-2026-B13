package day64;


public class ThreadUsingLambda {

	public static void main(String[] args) {
		System.out.println("Prime thread name "+ Thread.currentThread().getName());
		int number=7;
		Runnable thread1=()->{
			System.out.println("Perfect thread name "+ Thread.currentThread().getName());
			int sum=0;
			for(int i=1;i<number;i++)
			{
				if(number%i==0)
					sum+=i;
			}
			
			if(number==sum)
				System.out.println(number +" is Perfect");
			else
				System.out.println(number +" is Not Perfect");
		};
		
		Runnable thread2=()->{
			System.out.println("Prime thread name "+ Thread.currentThread().getName());
			int flag=0;
			for(int i=2;i<number;i++)
			{
				if(number%i==0)
				{
					flag=1;
					break;
				}
					
			}
			
			if(flag==0)
				System.out.println(number +" is Prime");
			else
				System.out.println(number +" is Not Prime");
		};
		
		Thread tx1=new Thread(thread1,"perfect");
		tx1.start();
		
		Thread tx2=new Thread(thread2,"prime");
		tx2.start();

	}

}
