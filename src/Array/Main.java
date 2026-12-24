package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Arrayss arr=new Arrayss();
        int []a={15,2,83,43,5,22,3,1,100};
        arr.shift_left_delete(a,3);
        arr.shift_left_delete(a,3);

        arr.traversal(a);

//        Arrays.sort(a);
//       arr.traversal(a);
//       int result=arr.binarySearch(a,33,0,a.length-1);
//
//       if(result!=-1)
//        System.out.println("value found at index:"+result);
//       else
//           System.out.println("value not found ");


        // a[3]=16;
//        arr.delete(a,9);
        //arr.traversal(a);




        // int []a2= new int[7];
        //arr.input(a2);






        //   arr.reverse_traversal(a);
        // arr.traversal2(a);




        //System.out.println(Arrays.toString(a2));



    }

}