package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      //  Scanner scanner=new Scanner(System.in);
        Arrayss arr=new Arrayss();

        int numbers[]={1,2,3,4,5};
        //int numbers2[]=new int[2];
        //arr.input(numbers2);
        //numbers[2]=7;   update one element
//numbers={2,3,4,6,1,8,9};
//Arrays.sort(numbers);to order array



       // System.out.println(Arrays.toString(numbers2));
         //System.out.println("The element are:");
       // for(int i=0; i<numbers.length;i++)
            //System.out.println(numbers[i]);
           // System.out.println("index["+i+"]="+numbers[i]);
       // arr.update(numbers,3,16);
       // arr.delete(numbers,4);
      //  arr.Treavels(numbers);
       // int result=arr.linearSearch(numbers,5);
        int result=arr.BinarySearch(numbers,0,numbers.length-1,4);


        if (result !=-1){
            System.out.println("value found at index :"+result);
        }else
            System.out.println("vlaue not found");

       // System.out.println(result);
      //  arr.Treavels2(numbers);
      //  arr.revers_Treavels(numbers);

    }
}
