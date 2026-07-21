package date_20260719.回形针输出;

/**
 * 类名：demo03_生成回形针数
 * 包名：date_20260719
 * 描述：
 *输出回形数据，考查头脑逻辑，循环判定界限。
 * 首先需要能循环走，使用while循环循环右，下，左，上。
 * 然后需要知道什么时候需要拐弯，不能继续在一个方向上走就需要拐弯（出界或者已经赋值）
 * 还需要知道什么时候结束，达到终点。也就是while循环的判出条件是什么：一个点到上下左右都无法走了就结束了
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
        boolean toright = true ;
        boolean toleft = true;
        boolean tosouth = true;
        boolean tonorth = true;

        while (true){
                while(true){//向右走
                    if(j+1>=rows){
                        break;
                    }
                    if( matrix[i][j+1] == 0){
                        //向右，判断是否还有没有赋值的数
                        num++;
                        matrix[i][j+1] = num;

                        j++;
                    }else{

                        break;
                    }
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
                        break;
                    }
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

                        break;
                    }
                }

                while(true){//向上走
                    if(i-1 < 0 ){

                        break;
                    }
                    if(matrix[i-1][j] == 0){

                        num++;
                        matrix[i-1][j] = num;
                        i--;
                    }else{

                        break;
                    }
                }

            //判断是否已经到了终点
            if(i+1>=rows){//判断向右是否有路
                toright = false;
            }else{
                if(matrix[i+1][j]>0){
                    toright = false;
                }
            }
            if(j+1>=rows){
                tosouth = false;
            }else{
                if(matrix[i][j+1]>0){
                    tosouth = false;
                }
            }

            if(i-1<0){
                toleft = false;
            }else{
                if(matrix[i-1][j]>0){
                    toleft = false;
                }
            }

            if(j-1<0){
                tonorth = false;
            }else{
                if(matrix[i][j-1]>0){
                    tonorth = false;
                }
            }

            if(toright == false && tosouth == false && toleft == false && tonorth == false){
                System.out.printf("已经到达终点，此时的位置位于:(%d,%d),终点的数值是%d",i,j,matrix[i][j]);
                System.out.println();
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
