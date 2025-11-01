public class encap {
    private String name;
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    private int withdraw;
    private int deposit;
    private int balance;
    public void setWithdraw(int modelwithdraw){
       withdraw= modelwithdraw;
    }
    public int  getWithdraw(){
        return withdraw;
    }
    public void setdeposit(int modeldeposit){
       deposit= modeldeposit;
    }  public int  getdeposit(){
        return deposit;
    }
    public void setbalance(int modelbalance){
   balance=     modelbalance;
    }
    public int  getbalance(){
        return balance;
    }


public static void main(String[] args) {
   encap a=new encap();
   a.setName("Moni");
   System.out.println(a.getName());
   a.setWithdraw(5000);
   a.setdeposit(600);
   a.setbalance(2000);
    System.out.println( a.getWithdraw());
    System.out.println(a.getdeposit());
    System.out.println(a.getbalance());

}


}
/*output
Moni
5000
600
2000
 */