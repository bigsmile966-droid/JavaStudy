package date_20260705;

/**
 * 类名：demo_杨辉三角
 * 包名：date_20260705
 * 描述：
 * 列数不相等的二维数组声明与初始化循环赋值
 * 二维数组输出
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/7/5 23:52
 */
public class demo_杨辉三角 {
    public static void main(String[] args) {
        int[][] arr = new int[10][];
        arr[0] = new int[]{1};
        arr[1] = new int[]{1, 1};
        for (int i = 2; i <= 9; i++) {
            arr[i] = new int[i+1];
            arr[i][0] = 1;
            arr[i][i] = 1;
            for (int j = 1; j < i; j++) {

                arr[i][j] = arr[i - 1][j - 1] + arr[i-1][j];

            }


        }
        for (int[] row : arr) {
            for (int num : row) {
                System.out.print(num + "\t");
            }
            System.out.println();
        }
    }
}




























