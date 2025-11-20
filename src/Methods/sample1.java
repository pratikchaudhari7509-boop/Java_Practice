package Methods;

public class sample1 {



    public static void main(String[] args) {

        demo();
       sample1 d=new sample1();
       d.demo2();

       sample2 e=new sample2();
       e.demo4();

       sample2.demo3();

    }

    public static void demo()
    {
        System.out.println("static methods from same class");
    }

    public void demo2()
    {
        System.out.println("Non static method from same class");
    }
}
