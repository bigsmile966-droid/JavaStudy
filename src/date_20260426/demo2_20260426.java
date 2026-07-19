package date_20260426;

/*
   找出100以内的所有素数
   素数是除了可以被1和本身整除其他不行
   暴力解法：遍历1到自身，一个个去整除看哪个
   坚持就是胜利
   注意只需要遍历到<=Math.sqrt(i)
 */
public class demo2_20260426 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 1; i <= 100; i++) {
            boolean isZhi = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {//非质数
                if (i % j == 0) {
                    isZhi = false;
                    break;
                }
            }
            if (isZhi) {
                count++;
                System.out.println(i);
            }

        }
        System.out.println("总数为：" + count);

    }

}
