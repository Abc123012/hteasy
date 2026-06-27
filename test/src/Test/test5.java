package Test;

import java.util.Random;

public class test5 {
    static void main() {
        int arr[]={33,5,22,44,55};
        //打乱数组中数字顺序
        Random r=new Random();
        for (int i = 0; i < arr.length; i++) {
            int randomindex= r.nextInt(arr.length);
            int temp=arr[i];
            arr[i]=arr[randomindex];
            arr[randomindex]=temp;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
