package date_20260426;

import java.util.Scanner;

/**
 * 类名：demo4_20260426
 * 包名：date_20260426
 * 描述：数组学习
 * 读入5个学生成绩，输出等级
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/4/26 17:36
 */
public class demo6_20260426 {
    public static void main(String[] args) {
        double[] studentScores = new double[5];
        double maxScore = 0;
        System.out.println("输入5个学生成绩：");
        Scanner input = new Scanner(System.in);
        for(int i = 0;i<5;i++){
            studentScores[i] = input.nextDouble();
            if(studentScores[i]>maxScore){
                maxScore = studentScores[i];
            }
        }
        System.out.println("最高分"+String.format("%.2f",maxScore));
        input.close();
    }
}
