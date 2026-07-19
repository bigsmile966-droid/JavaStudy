package date_20260426;

/*
   使用while(true)制造死循环
   生成1-100之间的随机数，直到生成了97这个数，统计用了几次
 */
public class demo3_20260426 {
    public static void main(String[] args) {
        int count = 0;
        while(true){
            int rand = (int)(Math.random()*10+1);
            System.out.println(rand);
            count++;
            if(rand == 8){
                break;
            }
        }
        System.out.println("共用了"+count+"次");

    }

}
