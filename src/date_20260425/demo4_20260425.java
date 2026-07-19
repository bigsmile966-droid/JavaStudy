package date_20260425;

import java.util.Scanner;

/*
    随机生成数，猜这个数是多少
 */
public class demo4_20260425 {
    public static void main(String[] args) {
        System.out.println("游戏开始了，请输入：");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int rand = (int)(Math.random()*100+1);
        int counts = 1;
        while(num!=rand){
            if(num>rand){
                System.out.printf("第%d次，猜大了,Again:\n",counts);
                counts++;
                num = input.nextInt();
            }else{
                System.out.printf("第%d次，猜小了,Again:\n",counts);
                counts++;
                num = input.nextInt();
            }


        }
        System.out.printf("第%d次输出，在这一次你完成了这场无聊的游戏，你真棒！",counts);


    }

}
