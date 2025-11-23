package StarPattern;

public class sample3 {
    public static void main(String[] args) {
        {
//            * * * * *
//            * * * * *
//            * * * * *

            int row =3;
            int col=5;
            int star =5;

            //outer loop for row
            for (int i=1;i<=row;i++)
            {
             for (int j=1;j<=col;j++)
             {
                 System.out.print(" *");
             }
                System.out.println();
            }
        }
    }
}
