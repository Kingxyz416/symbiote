class task implements Runnable{
    public void run(){
        for(int i = 1 ; i < 5 ; i++ ){
            System.out.println(Thread.currentThread().getName() + " : " + i );
            
        }
    }
}



public class thrd2 {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(new task(), "worker  ");
        t.start();
        System.out.println(t.getState());
        t.setPriority(Thread.NORM_PRIORITY);
        
        
        Thread t2 = new Thread(() -> System.out.println("lamda thraed"));
        t2.start();
        

        
    }
    
}
