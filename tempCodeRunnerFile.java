import java.util.Scanner;
public class Test{
    public static void Prog(int n) {
        Scanner sc=new Scanner(System.in);
        
        int [] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
        //logic
        int pdt=1;
        int maxpdt=1;
        for(int l=0;l<=arr.length;l++){
                pdt=arr[l]*arr[l+1];
                if(pdt>maxpdt){
                    maxpdt=pdt;
                }
        }
        System.out.println(maxpdt);
    }
    public static void main(String[] args) {
        Prog(4);
    }
}