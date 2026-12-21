public class GreaterLess {
    static void greatLess (int[]arr){

        for(int i = 0;i<arr.length;i++){
            if(arr[i] > 50 && arr[i] < 100){
                System.out.println(arr[i]);

            }
        }
    }

    public static void main (String[] args)
    {
        int []arr = {45,67,100,52,99,120,50};
         greatLess(arr);
       // System.out.println(result);

    }
    
}

