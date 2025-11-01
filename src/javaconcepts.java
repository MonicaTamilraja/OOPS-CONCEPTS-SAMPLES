 import java.io.FileNotFoundException;//date and time formatting and inner class concepts
 import java.time.LocalTime;
import java.time.LocalDateTime;
 import java.time.format.DateTimeFormatter;
class concepts {
void start(){
    System.out.println("outer class");
}
    int x = 5;


    public String add(String var, String vari) throws ArrayIndexOutOfBoundsException{
        return var + vari;

    }

    class sample {
        int y = 10;

    }}
class main {
    public static void main(String[] args) {
        concepts a = new concepts();

        concepts.sample inner = a.new sample();

        System.out.println("INNERCLASS:" + " " + inner.y + " " + "OUTERCLASS:" + a.add("Moni", "ca"));
        concepts b = new concepts() {
            public void start() {
                System.out.println("anonymous class");
            }
        };//try with resources
        b.start();//anonymous class
        a.start();//outerclass

        main c=new main();
        LocalTime d= LocalTime.now();
        LocalDateTime E= LocalDateTime.now();
        DateTimeFormatter formatter=   DateTimeFormatter.ofPattern("dd-MM-yy HH:mm:ss");
        String formatted=E.format(formatter);
        System.out.println("CURRENT TIME IS:"+d);//time
        System.out.println("Before formatting "+E);//date and time
        System.out.println("After formatting "+formatted);//datetime formatting
        int age=10;
        if(age>=18){    throw new ArithmeticException("age must should be 18");
        }
        try{
            int[] z={1,2,3,4};
            System.out.println(z[6]);//exception handling
        }
        catch(ArithmeticException e) {
            e.printStackTrace();

        }catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e);

        }

    }
}

/*output
INNERCLASS: 10 OUTERCLASS:Monica
anonymous class
outer class
CURRENT TIME IS:13:54:13.112657400
Before formatting 2025-10-28T13:54:13.112657400
After formatting 28-10-25 13:54:13
java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 4

Process finished with exit code 0


 */