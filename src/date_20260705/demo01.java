package date_20260705;

/**
 * 类名：demo01
 * 包名：date_20260705
 * 描述：用于基本数组的定义
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/7/5 23:12
 */
public class demo01 {
    public static void main(String[] args) {
        int[][] arr = new int[3][];
        arr[0] = new int[]{3,5,8};
        arr[1] = new int[]{12,9};
        arr[2] = new int[]{7,0,6,4};
        int total = 0;
        for(int i = 0;i<3;i++){
            for(int j = 0;j<arr[i].length;j++){
                total += arr[i][j];

            }
        }
        System.out.println(total);

    }

}
