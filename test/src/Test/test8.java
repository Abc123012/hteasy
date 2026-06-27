package Test;

public class test8 {
    static void main() {
        printarr(new int[]{1,2,3,4,5,6,7,8,9,10});
    }
    public static void printarr(int[] arr){
        System.out.print ("[");
        for (int i = 0; i < arr.length; i++) {
            if(i==arr.length-1)
            System.out.print(arr[i]);
            else System.out.print(arr[i]+",");
        }
        System.out.print ("]");
    }
}
