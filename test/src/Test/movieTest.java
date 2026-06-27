package Test;

import java.util.ArrayList;

public class movieTest {
    static void main() {
        ArrayList<movie>list=new ArrayList<>();
        movie m1=new movie("唐顿庄园",01,"lina",189);
        movie m2=new movie("变形金刚",02,"刘德华",777);
        movie m3=new movie("唐顿庄园",03,"黄经济",666);
        movie m4=new movie("园",04,"monkey",999);
        list.add(m1);
        list.add(m2);
        list.add(m3);
        list.add(m4);
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i).getName()+","+list.get(i).getActor()+","+list.get(i).getPrice()+","+list.get(i).getId());
        }
        contain(03,list);
    }
    //构造方法用id查找电影
    static void contain(int id,ArrayList<movie>list) {
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getId()==id){
                System.out.println(list.get(i).getName()+","+list.get(i).getActor()+","+list.get(i).getPrice()+","+list.get(i).getId());
            }
        }



    }
}
