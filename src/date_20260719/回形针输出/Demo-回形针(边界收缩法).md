# Demo-回形针

# 一、什么叫边界收缩？

假设：

```
int[][] arr = new int[4][4];
```

初始：

```
┌─────────────┐
│             │
│             │
│             │
│             │
└─────────────┘
```

我们定义四个边界：

```
top    上边界
bottom 下边界
left   左边界
right  右边界
```

初始：

```
top = 0
bottom = 3
left = 0
right = 3
```

表示：

当前有效区域：

```
0 0 0 0
0 0 0 0
0 0 0 0
0 0 0 0

↑       ↑
top   bottom

←       →
left   right
```

------

# 二、第一圈怎么走？

目标：

填：

```
1  2  3  4
12 13 14 5
11 16 15 6
10 9  8  7
```

------

## 第一步：向右填充

沿着 top 行：

```
for(int j=left;j<=right;j++)
```

图：

```
→ → → →
1 2 3 4
0 0 0 0
0 0 0 0
0 0 0 0
```

填完：

上边界已经使用。

所以：

```
top++;
```

变：

```
top=1
```

剩余：

```
0 0 0
0 0 0
0 0 0
```

------

## 第二步：向下填充

沿右边：

```
for(int i=top;i<=bottom;i++)
```

结果：

```
1  2  3  4
0  0  0  5
0  0  0  6
0  0  0  7
```

右边使用完：

```
right--;
```

------

## 第三步：向左填充

沿底边：

```
for(int j=right;j>=left;j--)
```

结果：

```
1  2  3  4
0  0  0  5
0  0  0  6
10 9  8  7
```

底边使用：

```
bottom--;
```

------

## 第四步：向上填充

沿左边：

```
for(int i=bottom;i>=top;i--)
```

结果：

```
1  2  3  4
12 0  0  5
11 0  0  6
10 9  8  7
```

左边使用：

```
left++;
```

------

# 三、第二圈继续

现在边界：

```
top=1
bottom=2
left=1
right=2
```

剩余区域：

```
13 14
16 15
```

继续：

向右：

```
13 14
```

向下：

```
15
```

向左：

```
16
```

结束。

------

# 四、完整代码

```
import java.util.Scanner;

public class SpiralMatrix {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("请输入矩阵大小:");

        int n = scanner.nextInt();


        // 创建二维数组
        int[][] arr = new int[n][n];


        // 当前填写数字
        int num = 1;


        // 四个边界

        // 上边界
        int top = 0;

        // 下边界
        int bottom = n - 1;

        // 左边界
        int left = 0;

        // 右边界
        int right = n - 1;



        /*
            只要还有区域没有填

            就继续循环
        */
        while(top <= bottom && left <= right){



            // =====================
            // 1. 从左向右
            // =====================

            for(int j = left; j <= right; j++){

                arr[top][j] = num++;

            }


            // 上边界向内缩
            top++;



            // =====================
            // 2. 从上向下
            // =====================

            for(int i = top; i <= bottom; i++){

                arr[i][right] = num++;

            }


            // 右边界向内缩

            right--;



            // =====================
            // 3. 从右向左
            // =====================

            if(top <= bottom){

                for(int j = right; j >= left; j--){

                    arr[bottom][j] = num++;

                }


                // 下边界缩小
                bottom--;

            }



            // =====================
            // 4. 从下向上
            // =====================

            if(left <= right){

                for(int i = bottom; i >= top; i--){

                    arr[i][left] = num++;

                }


                // 左边界缩小
                left++;

            }

        }



        // 输出矩阵

        for(int i=0;i<n;i++){

            for(int j=0;j<n;j++){

                System.out.printf("%3d",arr[i][j]);

            }

            System.out.println();

        }

    }
}
```