package Arrays;

import java.util.Scanner;

public class Arrayss {
    Scanner scanner = new Scanner(System.in);

    public void Treavels(int[] a) {
        System.out.println("The element are:");
        for (int i = 0; i < a.length; i++) {
            System.out.println("index[" + i + "]=" + a[i]);
        }

    }

    public void Treavels2(int[] a) {
        System.out.println("The element are:");
        //for each
        for (int e : a) {
            System.out.println(e);
        }
    }

    public void revers_Treavels(int[] a) {
        System.out.println("The element are:");
        for (int i = a.length - 1; i >= 0; i--) {
            System.out.println("index[" + i + "]=" + a[i]);
        }

    }

    public void input(int[] a) {
        System.out.println("enter" + a.length + "e number...");
        for (int i = 0; i < a.length; i++)
            a[i] = scanner.nextInt();
    }


    public void update(int[] a, int index, int nvalue) {
        if (index < 0 || index >= a.length)
            System.out.println("Index not found");
        else
            a[index] = nvalue;
    }

    public void delete(int[] a, int index) {
        if (index < 0 || index >= a.length)
            System.out.println("Index not found");
        else
            a[index] = 0;

    }

    public  int linearSearch(int[] a, int Svalue) {
        for (int i = 0; i < a.length; i++) {
            if (Svalue == a[i]) {
                return i;

            }


        }
        return -1;
    }
    public int BinarySearch(int[]a,int findex,int lindex,int Svalue){
        while (findex<=lindex){
            int mid=(findex+lindex)/2;
            if (Svalue==a[mid])
                return mid;
            if (Svalue>a[mid])
                findex=mid+1;
            if (Svalue<a[mid])
                lindex=mid-1;

        }


          return -1;
    }


}


