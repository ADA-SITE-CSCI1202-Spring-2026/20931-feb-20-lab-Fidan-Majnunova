package Week3Array_and_String;
import java.util.Scanner;

public class task2 {
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++)
            if (arr[i] < min)
                min = arr[i];
        return min;
    }
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++)
            if (arr[i] > max)
                max = arr[i];
        return max;
    }
    public static int[] findMinMax(int[] arr) {
        int min = arr[0], max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            if (arr[i] > max) max = arr[i];
        }
        return new int[]{min, max};
    }
    public static void main(String[] args) {
        if (args.length > 0) {
            int[] a = new int[args.length];
            for (int i = 0; i < args.length; i++)
                a[i] = Integer.parseInt(args[i]);

            int[] r = findMinMax(a);
            System.out.println("Min = " + r[0] + ", Max = " + r[1]);
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        int[] r2 = findMinMax(arr);
        System.out.println("Min = " + r2[0] + ", Max = " + r2[1]);
        sc.close();
    }
}