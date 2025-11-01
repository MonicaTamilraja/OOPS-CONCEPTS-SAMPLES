import java.util.ArrayList;
import java.util.function.Consumer;

    interface joy{
        abstract void happy();
    }
interface  parameter{

    int add(int a,int b);

}
    public class lambda extends Thread{
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        System.out.println("Arraylist of lambda elements are");
        numbers.forEach((n) -> {
            System.out.println(n);
        });//for each lambda
        System.out.println("Assigning to variables of lambda elements are");
        Consumer object=((z) ->{  System.out.println(z);});
        numbers.forEach(object);
        joy g=(()-> {
            System.out.println("functional interface of lambda");

        });
        g.happy();
        parameter add=((a,b)->(a+b));
        parameter multiply=((a,b)->(a*b));
        System.out.println("addition:"+add.add(5,10)+"multiply:"+multiply.add(10,5));
        Thread t1=new Thread(()-> {
           for (int  i = 1; i <= 5; i++) {

                System.out.println("LAMBDA USING THREAD:"+Thread.currentThread().getName() + i);
            }
        });
        t1.start();
        }}
/*OUTPUT

Arraylist of lambda elements are
1
2
3
4
5
Assigning to variables of lambda elements are
1
2
3
4
5
functional interface of lambda
addition:15multiply:50
LAMBDA USING THREAD:Thread-01
LAMBDA USING THREAD:Thread-02
LAMBDA USING THREAD:Thread-03
LAMBDA USING THREAD:Thread-04
LAMBDA USING THREAD:Thread-05

Process finished with exit code 0

 */