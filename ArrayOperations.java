import java.util.*;

class ArrayOperations{
    int[] arr;
    boolean sorted;
    ArrayOperations(){
        this.arr = new int[5];
        this.sorted = false;
    }
    ArrayOperations(int[] arr){
        this.arr = arr;
        this.sorted = false;
    }
    int[] sortArray(){
        if(this.sorted){
            return this.arr;
        }
        for(int i=0;i<this.arr.length-1;i++){
            for(int j=i+1;j<this.arr.length;j++){
                if(this.arr[i]>this.arr[j]){
                    int temp = this.arr[i];
                    this.arr[i] = this.arr[j];
                    this.arr[j] = temp;
                }
            }
        }
        this.sorted = true;
        return this.arr;
    }
    int[] get2ndMinMax(){
        if(!this.sorted){
            this.sortArray();
        }
        int min = this.arr[1];
        int max = this.arr[this.arr.length-2];
        return new int[]{min,max};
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
        int[] minmax = obj.get2ndMinMax();
        System.out.println("2nd lowest: "+minmax[0]+", 2nd highest: "+minmax[1]);
        scanner.close();
        return;
    }
};