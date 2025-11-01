abstract class AnimalAbstract {
    abstract void sound();
    abstract void behaviour();
}

class dog extends AnimalAbstract {
    void sound() {
        System.out.println("eee");
    }

    void behaviour() {
        System.out.println("oh oh");
    }

    static class cat extends AnimalAbstract {
        void sound() {
            System.out.println("meow");
        }

        void behaviour() {
            System.out.println("ho ho");
        }

        public static void main(String[] args) {
            AnimalAbstract b = new dog();
            AnimalAbstract c = new cat();
            b.sound();
            b.behaviour();
            c.sound();
            c.behaviour();
        }
    }
}

/*output:
eee
oh oh
meow
ho ho
 */