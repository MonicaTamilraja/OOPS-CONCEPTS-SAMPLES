
//interface
interface sampleinterface {
    void developer();
    void application();
}
interface team{
    void teamwork();
    void output();
}
public class Interfaceproject implements sampleinterface,team {


    @Override
    public void developer() {
        System.out.println("development team" );
    }

    @Override
    public void application() {
        System.out.println("applictaion team ");
    }
    public   void teamwork(){
        System.out.println( "tem work");
    }
    public  void output(){
        System.out.println("output" );
    }

    public static void main(String[] args) {
        Interfaceproject a=new Interfaceproject();
        a.developer();
        a.application();
        a.output();
        a.teamwork();}
    }
/*output
development team
applictaion team
output
tem work

Process finished with exit code 0
 */