package Test;
import java.util.Scanner;
public class test3 {
    static void main() {
        //定义数组{33,5,22,44,55,33}
        int arr[]={33,5,22,44,55,33};
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个数字：");
        int number=sc.nextInt();
        boolean flag=false;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==number){
                flag=true;
                System.out.println("数字"+number+"在数组中的索引为："+i);
                break;
            }


        }
        if(!flag){
            System.out.println("数字"+number+"不在数组中");
        }





    }
}
