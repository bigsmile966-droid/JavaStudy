package date_20260719;

/**
 * 类名：demo_生成不重复的数组2
 * 包名：date_20260719
 * 描述：重复值校验
 *思路： 在生成新数据时校验到为重复，对循环值i--,重新对该值进行校验
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/7/19 22:32
 */
import java.util.Random;
public class demo_生成不重复的数组2 {
    public static void main(String[] args) {
        Random random = new Random();
        int[] arr = new int[10];
        int genCount = 0;
        for (int i = 0; i < 10; i++) {
            arr[i] = random.nextInt(15) + 1;
            genCount++;
            System.out.print("当前数组为");
            for (int j = 0; j < i; j++) {
                System.out.print(arr[j] + "\t");

            }
            System.out.println();
            System.out.printf("第%d次校验的值是%d%n", genCount, arr[i]);

            for (int j = 0; j < i; j++) {   //当 j=0 不进入循环；循环找重
                if (arr[i] == arr[j]) {
                    System.out.printf("重复了,重新生成！");
                    System.out.println();
                    i--;
                }
            }
        }
    }
}
