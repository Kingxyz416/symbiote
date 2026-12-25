class counter{
    int count = 0;
    synchronized void increment(){
        count++;
        
    }
}


public class sync {
    public static void main(String[] args) throws InterruptedException {
        counter c = new counter();
        Runnable r = () -> {for(int i = 0; i < 1000 ; i++) c.increment();};
        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r);
        t1.start();
        t1.join();
        t2.start();
        t2.join();
        System.out.println(c.count);
        
    }
}
