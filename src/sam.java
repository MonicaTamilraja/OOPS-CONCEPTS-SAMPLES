public class sam extends Thread{    public static int amount=0;
    public static void main(String[]args){

    sam t1=new sam();
        sam t2=new sam();
    t1.start();


        t2.start();    t1.setName("Thread 1");t2.setName("Thread 2");
            while (t1.isAlive()){
        System.out.println("thread is alive and is concurrency so order may not predictable");
    break;}System.out.println("Final amount before increment: "+amount);
    amount++;
        System.out.println("Final amount after increment: "+amount);



}
    public void run() {

        System.out.println(amount++);
        for(int i=0;i<=5;i++){
            System.out.println(Thread.currentThread().getName()+":"+i);

        }
    } }//concurrency
/*output
thread is alive and is concurrency so order may not predictable
1
0
Thread 2:0
Thread 2:1
Thread 2:2
Thread 2:3
Thread 2:4
Thread 2:5
Thread 1:0
Thread 1:1
Thread 1:2
Thread 1:3
Thread 1:4
Thread 1:5
Final amount before increment: 2
Final amount after increment: 3

Process finished with exit code 0

 */