package StarPattern;

public class sample13 {
    public static void main(String[] args) {

//          8
////        8 8
////        8 8 8
////        8 8 8 8
////        8 8 8 8 8
////        8 8 8 8
////        8 8 8
////        8 8
////        8
        int row=9;
        int star=1;

        for(int i=1;i<=row;i++)
        {
            for(int j=1;j<=star;j++)
            {
                System.out.print( " 8");
            }
            System.out.println();
            if(i<5){
                star++;
            }else{
                star--;
            }
        }
    }
}
