package Test;

import java.util.Random;

public class test7 {
    static void main() {
        Random r=new Random();
        int[]arr=new int[10];
        for (int i = 0; i < 10; i++) {
            int num=r.nextInt(100)+1;
            if(!contains(arr,num))
            arr[i]=num;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }

    }
    public static boolean contains(int[]arr, int target){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==target){
                return true;
            }
        }
        return false;
    }
}
