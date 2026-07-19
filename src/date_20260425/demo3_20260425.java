package date_20260425;

import static java.lang.Math.max;
import static java.lang.Math.min;

/*
    求最大公约数和最小公倍数
 */
public class demo3_20260425 {
    public static void main(String[] args) {
        int num1 = 38;
        int num2 = 10;
        int max = max(num1,num2);
        int min = min(num1,num2);
        int gongyueshu =0;
        int gongbeishu = 0;
        //最小公倍数
        for(int i = 1;i<=min;i++){
            if(max*i % min == 0){
                gongbeishu = max*i;
                break;
            }
        }
        //最大公约数
        for(int i = min;i > 0;i--){
            if(num1%i==0 && num2%i == 0){
                gongyueshu = i;
                break;
            }
        }
        System.out.println(gongbeishu);
        System.out.println(gongyueshu);

    }

}
