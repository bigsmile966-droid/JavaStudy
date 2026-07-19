package date_20260426;

import java.util.Scanner;

/**
 * 类名：demo4_20260426
 * 包名：date_20260426
 * 描述：数组学习
 * 输出星期几
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/4/26 17:36
 */
public class demo5_20260426 {
    public static void main(String[] args) {
        String[] arr = new String[]{"星期一","星期二","星期三","星期四","星期五","星期六","星期日"};
        System.out.println("输入1-7：");
        Scanner input = new Scanner(System.in);
        int day = input.nextInt();
        System.out.println(arr[day-1]);

    }
}
