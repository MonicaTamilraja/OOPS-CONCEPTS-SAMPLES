public class overload {
    public int add(int a,int b){
        System.out.println(a+b);
        return a+b;
    }
    public double add(double x,double y){
        System.out.println(x+y);
        return x+y;
    }
    public String add(String x,String k){
        System.out.println(x+k);
        return x+k;
    }


public static void main(String[] args) {
    overload a=new overload();
    a.add(5,6);
    a.add(2.3,7.8);
    a.add("ANT","DRG");
}}