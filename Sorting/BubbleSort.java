package Sorting;

public class BubbleSort {
    static void Bubble(int[]arr){
        for(int i = 0;i<arr.length-1;i++){
            for(int j = 0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                }
            }
        }
    }
    static void PrintArray(int[]arr){
        for(int value : arr){
            System.out.println(value+" ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {5,3,81,94,76};
        Bubble(arr);
        PrintArray(arr);
        
    }
    
}
