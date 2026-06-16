public class Prefixsu {
    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5};

        // create prefix array to store the prefix sum of array
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];

        for(int i = 1; i < arr.length; i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

        System.out.println("total sum is " + prefix[arr.length-1]);
        //now in prefixum array using l,r calculate sum bw l,r
        int l = 1;
        int r = 4;

        int result = prefix[r] - prefix[l-1];//important formula
        System.out.println("result is " + result);
    }
}