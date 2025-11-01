public class threadSample  extends Thread {
    public static class samplerunnbale implements Runnable {

        @Override
        public void run() {
            System.out.println("Thread is running inside Runnable thread");
        }}

        public static void main(String[] args) throws InterruptedException {
            threadSample obj = new threadSample();
            System.out.println("Thread is running outside thread");
            obj.start();
            samplerunnbale  obj2 = new samplerunnbale ();
            Thread t=new Thread(obj2);
            t.start();
            int amount=0;
            Thread t2=new Thread();
            while (t2.isAlive()){
                System.out.println("thread is alive");
            }System.out.println(amount);
            amount++;
            t.join();
            obj.sleep(500);
            obj.setPriority(MIN_PRIORITY);
            t.setPriority(MAX_PRIORITY);
    }


        public void run() {
            System.out.println("Thread is running inside thread");

        }     }
