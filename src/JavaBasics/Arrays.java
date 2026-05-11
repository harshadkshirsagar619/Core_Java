package JavaBasics;

public class Arrays {
    public static void main(String[] args) {

        int arr[] = {1,2,3,4,5};

        int num[] = new int[5];

        num[0] = 23;
        num[1] = 3;
        num[2] = 2;
        num[3] = 13;
        num[4] = 233;

        System.out.println(num[3]);
        for (int i = 0;i< num.length;i++)
        {
            System.out.println(num[i]);
        }

        System.out.println(arr[2]);

    // For Each loop

        for(int a : num)
        {
            System.out.print(" "+a);
        }
    }
}
