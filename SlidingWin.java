/*public class SlidingWin {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k=3;
        int n=arr.length;
        int sum=0;
        for(int i=0;i<w;i++){
            sum+=arr[i];
        }
        int maxsum=sum;
        for(int i=w;i<arr/length;i++){
            sum=arr[i]-arr[i-w];
            maxsum=Math.max(maxsum,sum);
        }
            System.out.print("maxsum"+maxsum);
   
}*/
public class SlidingWin {

    static int maxSum(int[] arr, int k) {

        int windowSum = 0, maxSum = 0;

        // first window
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        maxSum = windowSum;

        // slide window
        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum + arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] arr = {500,300,400,200,600,100};
        int k = 4;
      

        System.out.println("Maximum Sales = " + maxSum(arr, k));
       
    }
}
