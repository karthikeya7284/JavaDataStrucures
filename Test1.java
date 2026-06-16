import java.util.Scanner;
public class Test1 {
    public static void Srav(){
         Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        
        int[] arr=new int[size];
        //enter the elements into arr
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        //main logic sum of all ele in an array
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
        }
        System.out.println(sum);
    }
    public static void main(String[] args)
    {
     
      Srav();
      Srav();
    }
    
    
}
