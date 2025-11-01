

enum level {//enum class
    red("RED"),
    green("GREEN"),
    blue("BLUE");

    private String description;



    private level(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
public class samenum{

    public static void main(String[] args) {
        level h=level.red;
        level k=level.blue;

        System.out.println("enum constructor: " +h+"code is "+h.getDescription());

        //default output for enum
        System.out.println("Loop through enum values are");
        for(level c:level.values()){//loop through enum
            System.out.println(c+"Constructor values:Codes are "+c.getDescription());
        }switch(k){//switch statement
    case red:
    { System.out.println("it is red");
        break;
    }
    case green:
    {
        System.out.println("it is green");    break;

    }
    case blue:{
                System.out.println("switch statement:it is blue");    break;

}
}
    }
}
/*output
enum constructor: redcode is RED
Loop through enum values are
redConstructor values:Codes are RED
greenConstructor values:Codes are GREEN
blueConstructor values:Codes are BLUE
switch statement:it is blue

Process finished with exit code 0

 */