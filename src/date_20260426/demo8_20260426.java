package date_20260426;

/**
 * 类名：demo4_20260426
 * 包名：date_20260426
 * 描述：数组学习
 * 找最值及其第一次出现的下标。
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/4/26 17:36
 */
public class demo8_20260426 {
    public static void main(String[] args) {
       int[] arr = new int[]{2,4,9,1,9};
       int maxNum = arr[0];
       int maxIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if(arr[i] > maxNum){
                maxNum = arr[i];
                maxIndex = i;
            }
        }
        System.out.println(maxNum);
        System.out.println(maxIndex);
    }
}
