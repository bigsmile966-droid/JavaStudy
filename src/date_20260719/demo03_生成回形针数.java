package date_20260719;

/**
 * 类名：demo03_生成回形针数
 * 包名：date_20260719
 * 描述：
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/7/19 22:57
 */
import java.util.Scanner;
public class demo03_生成回形针数 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int rows = scanner.nextInt();
        int[][] matrix = new int[rows][rows];
        int num = 1;
        matrix[0][0] = 1;
        int i=0,j = 0;
        while (true){
            //超出长度
            if(j+1>=rows || i + 1 >= rows){
                break;
            }
            //向右，判断是否还有没有赋值的数
            if(matrix[i][j+1] == 0 ){
                num++;
                matrix[i][j+1] = num;
                j++;
            }
            //向下
            if(matrix[i+1][j+1] == 0 ){
                num++;
                matrix[i][j+1] = num;
                j++;


                //
            }


        }


    }
}
