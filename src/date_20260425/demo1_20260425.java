package date_20260425;

import java.util.Scanner;
public class demo1_20260425 {
    public static void main(String[] args) {
        //产生三个随机数
        int rand1 = (int)(Math.random()*(6))+1;
        int rand2 = (int)(Math.random()*(6))+1;
        int rand3 = (int)(Math.random()*(6))+1;

        //输入
        Scanner input = new Scanner(System.in);
        String ya = input.next();

        boolean result = false;
        //判断
        switch(ya){
            case "豹":
                if(rand1==rand2 && rand1 == rand3){
                    result = true;
                }
                break;
            case "大":
                if(rand1+rand2+rand3 > 9){
                    result = true;
                }
                break;
            case "小":
                if(rand1+rand2+rand3 <= 9){
                    result = true;
                }
                break;
            default:
                System.out.printf("输入有误请重新输入");
                break;
        }
        System.out.println(result);
        System.out.println(rand1+" "+rand2+" "+rand3);
    }
}
