import java.util.Arrays;
//Given daily step counts, return how many days crossed 10,000 steps and the best day's steps,
//as [days, best].
//Input to the function:  [8000, 12000, 10500, 9000, 15000]
//Return from the function:  [3, 15000]

public class Hw11 {
    static int[] DailyStepBestdays(int[] steps){
        int days = 0;
        int best = 0;
        for(int i = 0;i<steps.length;i++){
            if(steps[i] > 10000){
                days++;

            }
            if(steps[i] > best){
                best = steps[i];
            }
        }
        return new int[]{days,best};

    }
    public static void main(String[] args) {
        int[]steps = {8000,12000,10500,9000,15000};
        System.out.println(Arrays.toString(DailyStepBestdays(steps)));
        
    }
    
}
