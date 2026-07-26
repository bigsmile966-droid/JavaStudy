package date_20260726;

/**
 * 类名：冒泡排序
 * 包名：date_20260726
 * 描述：冒泡排序，优化，进行判断是否已经排完了。排完了直接结束。
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/7/26 21:55
 */
import java.util.Random;
public class demo02_BubbleSort {
    public static void main(String[] args) {
        Random random = new Random();
        // 数组赋值
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            arr[i] = random.nextInt(100);
            System.out.print(arr[i] + "\t");
        }

            for (int i = 0; i < 10; i++) {
                boolean flag = true;//假设已经排好序
                for (int j = 0; j < arr.length-1-i; j++) {
                    int temp = arr[j];
                    if(arr[j] > arr[j+1]){
                        temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;

                        flag = false;

                    }


                }
                if(flag){
                    break;
                }

            }

        System.out.println();
        for (int j = 0; j < 10; j++) {
            System.out.print(arr[j] + "\t");
        }
    }
}
