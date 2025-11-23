package StarPattern;

public class sample12 {
    public static void main(String[] args) {
//      ******
//      *****
//      ****
//      ***
//      **
//      *
//      **
//      ***
//      ****
//      *****
//      ******

        int row=10;
       // int space=;
        int star=6;

        for(int i=1;i<=row;i++)
        {
            for(int j=1;j<=star;j++)
            {
                System.out.print(" *");
            }
            System.out.println();
            if(i<6)
            {
                star--;
            }else
            {
                star++;
            }
        }
    }
}
