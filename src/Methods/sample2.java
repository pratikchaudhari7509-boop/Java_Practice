package Methods;

public class sample2 {

    public static void main(String[] args) {

        demo3();

        sample2 e =new sample2();
        e.demo4();

    }

    public static void demo3()
    {
        System.out.println("static method from sample2 class");
    }

    public void demo4()
    {
        System.out.println("Non static method from sample2 class");
    }

    }
