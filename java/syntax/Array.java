package syntax;

public class Array {
    public static void main(String[] args) {
        int[] arr = new int[5];
        int[] arr2 = {1, 2, 3, 4, 5};

        int[][] arr2d = {{1, 2, 3}, {4, 5, 5}, {7, 8, 9}};


        arr[0] = 23;
        System.out.println(arr[0]);
        System.out.println(arr2d);
    }
}
