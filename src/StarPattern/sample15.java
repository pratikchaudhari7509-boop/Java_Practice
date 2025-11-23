package StarPattern;

public class sample15 {
    public static void main(String[] args) {

        int row=9;
        int star1=1;
        int space1=4;

        int star2=1;
        int space2=5;


        for (int i=1;i<=row;i++)
        {
            for(int k=1;k<=star1;k++)
            {
                System.out.print("*  ");
            }
            for(int j=1;j<=space1;j++)
            {
                System.out.print("  ");
            }
            for (int g=1;g<=star2;g++)
            {
                System.out.print("*  ");
            }
            for (int h=1;h<=space2;h++)
            {
                System.out.print("  ");
            }

            System.out.println();
            if(i<5){
                star1++;
                star2++;
                space1--;
                space2--;
            }
            else
            {  star1--;
                star2--;

                space1++;
                space2++;
            }

        }


    }
}
