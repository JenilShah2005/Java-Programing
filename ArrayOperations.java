import java.util.*;

class ArrayOperations{
    int[] arr;
    ArrayOperations(){
        this.arr = new int[5];
    }
    ArrayOperations(int[] arr){
        this.arr = arr;
    }
    int[] sortArray(){
        for(int i=0;i<this.arr.length-1;i++){
            for(int j=i+1;j<this.arr.length;j++){
                if(this.arr[i]>this.arr[j]){
                    int temp = this.arr[i];
                    this.arr[i] = this.arr[j];
                    this.arr[j] = temp;
                }
            }
        }
        return this.arr;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter 5 integers separated by space: ");
        int[] arr = new int[5];
        for(int i=0;i<5;i++){
            arr[i] = scanner.nextInt();
        }
        System.out.println("Original Array: "+Arrays.toString(arr));
        ArrayOperations obj = new ArrayOperations(arr);
        int[] sortedarr = obj.sortArray();
        System.out.println("Sorted Array: "+Arrays.toString(sortedarr));
        scanner.close();
        return;
    }
};