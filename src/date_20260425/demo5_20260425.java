package date_20260425;

/*
    折纸珠穆朗玛峰
    1:1*2
    2:2*2
    3:2*2*2
 */
public class demo5_20260425 {
    public static void main(String[] args) {
        double zhuHigh = 8848860;
        int counts = 0;
        double zhi = 0.1;
        while (zhi < zhuHigh) {
            counts++;
            zhi = Math.pow(2, counts) * 0.1;
        }
        System.out.println(counts);
    }


}
