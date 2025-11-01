import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class GenericWrapperRegExp <T> {
    private T val;


    public void setVal(T val) {
        this.val = val;
    }

    public T getVal() {
        return val;
    }

   public static <T>  void add(T[] item) {//array generic
        for (T i : item) {
            System.out.println(i);

        }
    }
    public static void main(String[] args) {
        GenericWrapperRegExp<Integer> A = new GenericWrapperRegExp<>();
        System.out.print("Default generic value:");
        A.setVal(5);
        System.out.println(A.getVal());//default generic class
        Integer[] numbers = {1, 2, 3, 4, 5};
        String[] parameter = {"Moni", "Hari", "geetha", "kavya", "harish"};
        GenericWrapperRegExp<String> B = new GenericWrapperRegExp<>();//array generic class
        System.out.println("Array of integer generic class are" );A.add(numbers);
        System.out.println("Array of String generic class are" ); B.add(parameter);
        Pattern pattern=Pattern.compile("w3schools",Pattern.CASE_INSENSITIVE) ;
        Matcher matcher=pattern.matcher("hello w3schools");
        boolean isFound=matcher.find();
        if(isFound){
            System.out.println("The pattern form of regular expression value is  found");
        }
Integer a=5;
       Character b='h';

        System.out.println("Wrapper classes are :"+a.intValue()+" "+"and "+b.charValue());
    }
    }
/*Output:
Default generic value:5
Array of integer generic class are
1
2
3
4
5
Array of String generic class are
Moni
Hari
geetha
kavya
harish
The pattern form of regular expression value is  found
Wrapper classes are :5 and h

Process finished with exit code 0

 */