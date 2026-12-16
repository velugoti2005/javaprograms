package thread;

class MyThread2 implements Runnable{

	@Override
	public void run() {
		System.out.println("Welcome to thread concept");
		System.out.println("Current thread is:"+Thread.currentThread().getName());
		
	}
	
}
public class MyThread1 {
	public static void main(String[] args) throws InterruptedException {
		MyThread2 mt1=new MyThread2();
		Thread t1=new Thread(mt1,"ram");
		Thread t2=new Thread(mt1,"sam");
		t1.start();
		Thread.sleep(10000);
		t2.start();
	}

}
