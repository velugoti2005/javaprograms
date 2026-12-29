package thread;



public class Demo2 extends Thread {

    public void run() {
        for(int i=1; i<=3; i++) {

            System.out.println(Thread.currentThread().getName()+":"+i);

            try {
                Thread.sleep(1000);
            }
            catch(InterruptedException e) {
                System.out.println(e);
            }

            Thread.yield();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Demo t1 = new Demo();
        t1.setName("sam");

        Demo t2 = new Demo();
        t2.setName("ram");

        Demo t3 = new Demo();
        t3.setName("raju");

        t1.start();
        t1.join();

        t2.start();
        t2.join();

        t3.start();
        t3.join();

        System.out.println("Main completed");
    }
}

    
