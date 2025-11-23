package StarPattern;

public class sample6 {
    public static void main(String[] args) {

        //*****
        // ****
        //  ***
        //   **
        //    *

        int row =5;
        int space=0;
        int star=5;

        for(int i=1;i<=row;i++)
        {
            for(int j=1;j<=space;j++)
            {
                System.out.println("");

                for (int k=1;k<=star;k++)
                {
                    System.out.print(" *");
                }

            }
            System.out.println();
            star--;
            space++;
        }
    }
}
