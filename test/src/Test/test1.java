package Test;

import java.util.Random;
import java.util.Scanner;
public class test1 {
    public static void main(String[] args) {
    //随机生成一个1-100的随机数
        Random r=new Random();
        int num=r.nextInt(100)+1;
        System.out.println("随机数字："+num);

        while(true){

            //猜数字
            Scanner sc=new Scanner(System.in);
            System.out.println("请输入数字：");
            int number=sc.nextInt();
            if(number==num){
                System.out.println("恭喜你猜对了");
                break;
            }else if(number>num){
                System.out.println("猜的数字太大了");
            }else{
                System.out.println("猜的数字太小了");

            }
        }

    }
}
