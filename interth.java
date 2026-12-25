class buffer{
    private int data ;
    private boolean answer = false;
    synchronized void put(int v ) throws InterruptedException{
        while(answer){
            wait();  // it releases all the deadlocks
        }
        data = v;
        answer= true ;
        System.out.println("produced " + v);
        notify(); // notifies all the waiting thread
    }
    synchronized void get() throws InterruptedException {
        while(!answer){
            wait();
        }
        System.out.println("consumed " + data);
        answer = false;
        notify();
    }
}
public class interth {
    public static void main(String[] args) throws InterruptedException {
        buffer b = new buffer();
         new Thread(() -> {         // thread constructor 
           try{
             for (int i = 1 ; i < 5; i ++){
                b.put(i);
            }
           }
           catch(InterruptedException e){
            System.out.println(e.getMessage());
           }
         }).start();
         new Thread(() -> {         // thread constructor 
           try{
             for (int i = 1 ; i < 5; i ++){
                b.get();
            }
           }
           catch(InterruptedException e){
            System.out.println(e.getMessage());
           }
         }).start();
    }
    
}
