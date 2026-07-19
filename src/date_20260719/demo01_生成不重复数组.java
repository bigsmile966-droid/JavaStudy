package date_20260719;

/**
 * 类名：demo01_生成不重复数组
 * 包名：date_20260719
 * 描述：生成不重复的数组元素
 * <p>
 * <p>
 * 输出数组
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/7/19 19:12
 *
 * 思路：重复校验与重新生成的逻辑是使用while，如果重复使用while(true)循环一直到没有出现出现重复的为止
 *
 * 创建数组 arr[6]
 * <p>
 * <p>
 * for(循环6次)
 * {
 * //生成一个随机数字
 * num = 随机产生1-30
 * <p>
 * <p>
 * while(数字已经存在)
 * {
 * //重新生成数字
 * num = 随机产生1-30
 * }
 * <p>
 * <p>
 * //数字没有重复
 * //保存到数组
 * arr[i]=num
 * <p>
 * }
 * <p>
 * <p>
 * 输出数组
 */

import java.util.Random;

public class demo01_生成不重复数组 {
    public static void main(String[] args) {
        Random random = new Random();
        int[] arr = new int[10];
        int genCount = 0;

        for (int i = 0; i < 10; i++) {  //打印查看生成
            genCount++;
            arr[i] = random.nextInt(15) + 1;
            System.out.print("当前数组为");
            for (int j = 0; j < i; j++) {
                System.out.print(arr[j] + "\t");

            }
            System.out.println();
            System.out.printf("第%d次校验的值是%d%n", i, arr[i]);

            while (true) {// 默认都是重复，进入校验。校验结果出现不重复用break跳出循环
                boolean flag = false;//标记为非重复的
                for (int j = 0; j < i; j++) {   //当 j=0 不进入循环；循环找重

                    if (arr[i] == arr[j]) {
                        genCount++;
                        arr[i] = random.nextInt(15) + 1; //重复了重新赋值，需要重新while进行校验
                        System.out.printf("重复了,重新生成！重新生成数：%d", arr[i]);
                        System.out.println();
                        flag = true;//重复的
                        break;
                    }
                }
                if (flag == false) {

                    break;
                }
            }


        }
        System.out.println("总共生成次数是" + genCount);
    }
}
