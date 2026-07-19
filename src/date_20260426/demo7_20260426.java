package date_20260426;

import java.util.Scanner;

/**
 * 类名：demo4_20260426
 * 包名：date_20260426
 * 描述：数组学习
 * 不规则数组输出
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/4/26 17:36
 */
public class demo7_20260426 {
    public static void main(String[] args) {
        int[][] arr = new int[5][];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = new int[i+1];
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = i+1;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.printf("%d\t",arr[i][j]);

            }
            System.out.println();

        }
    }
}
