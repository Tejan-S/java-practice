package Sorting;

public class SelectionSort {
    static  void SelectSort(int []arr){

        for(int i = 0;i< arr.length-1;i++){
            int min = i;
            for(int j = i+1;j<arr.length;j++){
                if(arr[j] < arr[min]){
                     min = j;
                }
            }
            int temp = arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
    }
    static void PrintArray(int[]arr){
        for(int value : arr){
            System.out.println(value + " ");
        }
    }
    public static void main(String[] args) {
        int []arr = {313,30,11,7,980};
        SelectSort(arr);
        PrintArray(arr);
        
    }
    
}
