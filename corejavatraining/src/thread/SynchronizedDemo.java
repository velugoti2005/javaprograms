package thread;
class BankAccount{
	int bal=1000;
	synchronized void withdraw(int amount)throws InterruptedException {
		while(bal<amount)
		{
			System.out.println(Thread.currentThread().getName()+" insufficient bal");
			System.out.println(Thread.currentThread().getName()+" waiting state............");
			wait();
		}
		System.out.println("Available balance:"+bal);
		System.out.println(Thread.currentThread().getName()+" withdaw sucess");
		bal-=amount;
		System.out.println(Thread.currentThread().getName()+" remaining bal:"+bal);
	}
	synchronized void deposite(int amount)
	{
		bal+=amount;
		System.out.println(Thread.currentThread().getName()+" deposite successful");
		notify();
	}
}
public class SynchronizedDemo {
	public static void main(String[] args) throws InterruptedException {
        BankAccount b=new BankAccount();
        Thread t1=new Thread(()->{
        	try {
        		b.withdraw(2000);
        	}
        	catch(InterruptedException ae)
        	{
        		ae.printStackTrace();
        	}
        });
        Thread t2= new Thread(()->{
        		b.deposite(2000);
        });
        t1.start();
        t1.sleep(2000);
        t2.start();
	}
}
