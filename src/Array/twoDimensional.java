package Array;

public class twoDimensional {

    public static void main(String[] args) {


        int [][] ar=new int[1][2];
//          0 1 col
//      0  10 20
//      1  30 40
//      2  50 60

        ar [0][0]=10;
        ar[0][1]=20;
        ar[1][0]=30;
        ar[1][1]=40;
        ar[0][0]=50;
        ar[2][1]=60;

        System.out.println(ar[0][0]);
        System.out.println("updated");


    }
}
