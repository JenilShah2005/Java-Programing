import java.util.*;

class ArrayOperations{
    int[] sortArray(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter 5 integers separated by space: ");
        int[] arr = new int[5];
        for(int i=0;i<5;i++){
            arr[i] = scanner.nextInt();
        }
        System.out.println("Original Array: "+Arrays.toString(arr));
        ArrayOperations obj = new ArrayOperations();
        int[] sortedarr = obj.sortArray(arr);
        System.out.println("Sorted Array: "+Arrays.toString(sortedarr));
        scanner.close();
        return;
    }
};