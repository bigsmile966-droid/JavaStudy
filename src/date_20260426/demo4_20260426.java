package date_20260426;

/**
 * 类名：demo4_20260426
 * 包名：date_20260426
 * 描述：数组学习
 * 定义了数组之后没有对数组进行赋值，数组的元素默认都是0
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/4/26 17:36
 */
public class demo4_20260426 {
    public static void main(String[] args) {
        int[] arr = new int[5];
        System.out.println("arr 数组的长度：" + arr.length);
        System.out.print("存储数据到 arr 数组之前：[");
        for (int i = 0; i < arr.length; i++) {
            if(i==0){
                System.out.print(arr[i]);
            }else{
                System.out.print("," + arr[i]);
            }
        }
        System.out.println("]");
    }
}
