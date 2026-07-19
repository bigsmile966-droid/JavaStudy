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
        int i=0,j = 0;//位置
        boolean toleft = true;
        boolean toright = true;
        boolean tonorth = true;
        boolean tosouth = true;
        while (true){
            toleft = true;
            toright = true;
            tonorth = true;
            tosouth = true;

            while(true){//向右走
                if(j+1>=rows){
                    toright = false;
                    toleft =true;
                    tonorth = true;

                    break;
                }
                if( matrix[i][j+1] == 0){
                    //向右，判断是否还有没有赋值的数
                    num++;
                    matrix[i][j+1] = num;
                    System.out.println(matrix[i][j+1]);
                    j++;
                }else{
                    toright = false;
                    toleft =true;
                    tonorth = true;
                    break;
                }
            }

            if(toright == false && tosouth == false){

                break;
            }

            while(true){//向下走

                if(i+1 >= rows){
                    tosouth = false;
                    tonorth = true;
                    toright = true;
                    break;
                }
                if(matrix[i+1][j] == 0){

                    num++;
                    matrix[i+1][j] = num;
                    i++;
                }else{
                    tosouth = false;
                    tonorth = true;
                    toright = true;
                    break;
                }
            }
            if(toleft == false && tosouth == false){
                break;
            }

            while(true){//向左走
                if(j-1 < 0 ){
                    toleft = false;
                    toright =true;
                    tosouth =true;
                    break;
                }
                if( matrix[i][j-1] == 0){

                    num++;
                    matrix[i][j-1] = num;
                    j--;
                }else{
                    toleft = false;
                    toright =true;
                    tosouth =true;
                    break;
                }
            }

            if(tonorth == false && toleft == false){
                break;
            }

            while(true){//向上走
                if(i-1 < 0 ){
                    tonorth = false;
                    tosouth = true;
                    toleft = true;
                    break;
                }
                if(matrix[i-1][j] == 0){

                    num++;
                    matrix[i-1][j] = num;
                    i--;
                }else{
                    tonorth = false;
                    tosouth = true;
                    toleft = true;
                    break;
                }
            }
            if(tonorth == false && toright == false){
                System.out.println("8888");
                break;

            }
        }
        for(int k=0;k<rows;k++){

            for(int l=0;l<rows;l++){

                System.out.printf("%d\t",matrix[k][l]);

            }

            System.out.println();
        }


    }
}
