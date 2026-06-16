public class Find{
    public static void main(String[] args) {
        int [] arr={1,2,3,5,6,7,8,9};
        int sum=0;
        int n=9;
        int expected_sum=n*(n+1)/2;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }

        System.out.println("Missing number is: "+(expected_sum-sum));
    }
}