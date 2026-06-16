import java.util.Scanner;
public class DupArray {
    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new sc.nextInt();
        int n = arr.length;
        int i=0;
        int j=0;
        for( i=0;i<arr.length;i++){
            for( j=i+1;j<arr.length;j++){
                if (arr[i]==arr[j] )
                {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }

    }
    
}
