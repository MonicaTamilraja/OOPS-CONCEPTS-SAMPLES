abstract class jobMarket {//abstract example
    abstract void govt();

    abstract void privatejob();
}

class work extends jobMarket{
    public void govt()
    {
        System.out.println("IT IS GOVT JOB");
    }

    public void privatejob() {
        System.out.println("IT IS PRIVATE JOB");
    }



    public static void main(String[]args){
        jobMarket a= new work() ;
        a.govt();a.privatejob();;


    }}
