public class Patrn6 {
    public static void main(String[] args) {
        int n=6;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i==j||i+j==n+1){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
        System.out.println();    
        }
    }
    
}
/*BUTTERFLY , number palindrome ,zig zag,spiral , wave ,boundary ,anti diagonal  */