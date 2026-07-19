package date_20260425;

/*
    水仙花数
    输出所有水仙花数
 */

public class demo2_20260425 {
    public static void main(String[] args) {
        //Scanner input = new Scanner(System.in);
        //int shuzi = input.nextInt();

        for (int i = 100; i < 1000; i++) {
            int bai = (int) (i / 100);
            int shi = (int) (i % 100 / 10);
            int ge = (int) (i % 100 % 10);
            if (i == bai * bai * bai + shi * shi * shi + ge * ge * ge) {
                System.out.println(i);
            }
        }
    }
}
