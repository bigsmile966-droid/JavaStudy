package date_20260426;

/**
 * 类名：demo4_20260426
 * 包名：date_20260426
 * 描述：数组学习
 * 求最大最小
 *
 * @author 爱学习的大款
 * @version 1.0
 * @date 2026/4/26 17:36
 */
public class demo10_20260426 {
    public static void main(String[] args) {
        int[] scores = new int[]{5,4,6,8,9,0,1,2,7,3};
        int maxScore = scores[0];
        int minScore = scores[0];
        int sumScore = 0;
        for (int score : scores) {
            if (score > maxScore) {
                maxScore = score;
            }
            if (score < minScore) {
                minScore = score;
            }
            sumScore += score;
        }
        int avgScore = (sumScore -maxScore-minScore)/(scores.length-2);
        System.out.println(avgScore);

    }
}
