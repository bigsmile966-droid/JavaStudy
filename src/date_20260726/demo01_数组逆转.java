package date_20260726;

/**
 * 类名：数组逆转
 * 包名：date_20260726
 * 描述：实现数组反转
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/7/26 13:18
 */
import java.util.Random;
public class demo01_数组逆转 {
    public static void main(String[] args) {
        Random random = new Random();
        // 数组赋值
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            arr[i] = random.nextInt(100);
            System.out.print(arr[i]+"\t");

        }


        int temp=0;
        for (int i = 0; i < arr.length/2; i++) {
            temp = arr[i];          // 先保存左边的数据
            arr[i] = arr[arr.length-1-i];  // 右边赋值给左边
            arr[arr.length-1-i] = temp;    // 保存的数据放到右边
        }
        System.out.println();
        for (int i = 0; i < 10; i++) {
            System.out.print(arr[i]+"\t");
        }
    }
}
