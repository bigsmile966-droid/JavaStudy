package date_20260425;

/*
   计算1到100的偶数个数以及和
 */
public class demo7_20260425 {
    public static void main(String[] args) {
        int num = 1;
        int sum = 0;
        int count = 0;
        do{
            if(num%2==0){
                sum += num;
                count++;
            }
            num++;
        }while(num<=100);
        System.out.println(sum+","+count);


    }


}
