public class Hollowpyramid {
    public static void main(String[] args) {
        int n=4;
        for(int i=1;i<=n;i++){
            for(int s=1;s<=(n-i);s++){
                //for s always take s<=n-i
                System.out.print(" ");
                for(int j=1;j<=i;j++){
                    if(j==i||j==1){
                        System.out.println("*");
                    }else{
                        System.out.print(" ");
                    }
                }
        System.out.println();        
        }
    }
        //bottom pattern
        for(int i=n-1;i>=1;i--){
            for(int s=1;s<=(n-i);s++){
                //for s always take s<=n-i
                System.out.print(" ");
                for(int j=1;j<=i;j++){
                    if(j==i||j==1){
                        System.out.println("*");
                    }else{
                        System.out.print(" ");
                    }
                }
        System.out.println();        
        }  
    }

    }
}
