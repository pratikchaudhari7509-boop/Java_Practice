package Array;

import java.lang.reflect.Array;
import java.util.Arrays;

public class singleDimensional
{
    public static void main(String[] args) {

        char [] grade= new char[3];
        grade[0]='A';
        grade[1]='B';
        grade[2]='C';

        System.out.println(grade[0]);
        System.out.println(grade.length);

        System.out.println("+++++++++++++++++++++++++++++++++++++++++++");

        String [] name=new String[6];

        name[0]="Pratik";
        name[1]="Rohit";
        name[2]="Sarvesh";
        name[3]="Snehal";
        name[4]="Harshal";
        name[5]="Vaibhav";
        name[0]="radha";   // reinitiliatio

        //System.out.println(name[5]); out off bound for length

        System.out.println(name[2]);
        System.out.println(name.length);

        System.out.println("+++++++++++++++++++++++++++++++++++++++++++");


        for (int i=0;i<=name.length-1;i++)
        {
            System.out.println(name[i]);
        }

        System.out.println("+++++++++++++++++++++++++++++++++++++++++++");

        //alphabetical order
        Arrays.sort(name);
        for (int i=0;i<= name.length-1;i++)
        {
            System.out.println(name[i]);
        }

        System.out.println("+++++++++decending order+++++++++++++++");

        //revers


        for(int i=name.length-1;i>=0;i--){

            System.out.println(name[i]);
        }

        int [] pin = {10,20,50,40,80};

        System.out.println(pin.length);


    }
        // secound way to declar


}

