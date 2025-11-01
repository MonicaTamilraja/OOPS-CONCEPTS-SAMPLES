public class override {
    public void sound(int a, int b) {

        System.out.println(a + b);

    }

}

class sample extends override {
    public void sound(int a,int b) {

        System.out.println(a *b);

    }


    public static void main(String[] args) {
        override a = new sample();
        a.sound(5, 10);
        sample b = new sample();
        b.sound(15,20);

    }
}
