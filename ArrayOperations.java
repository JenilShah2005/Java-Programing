import java.util.*;

class ArrayOperations{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter 5 integers separated by space: ");
        int[] arr = new int[5];
        for(int i=0;i<5;i++){
            arr[i] = scanner.nextInt();
        }
        System.out.println("Original Array: "+Arrays.toString(arr));
        scanner.close();
        return;
    }
};