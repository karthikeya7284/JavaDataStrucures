public class One {
    public static void One(int []arr)
    {
        int e=0;
        int o=0;
        int [] even=new int[arr.length];
        int [] odd=new int[arr.length];
        for(int i=0;i<arr.length;i++)
        {
            if(i%2==0){
                
                even[e]=arr[i];
                e++;

            }else{
                
                odd[o]=arr[i];
                o++;
            }
        }
        for(int i=0;i<even.length;i++){
            System.out.println("even numbers are "+even[i]);
        }
        for(int i=0;i<odd.length;i++){
            System.out.println("odd numbers are "+odd[i]);
        }
       
    }
    public static void main(String[] args){
        
        int [] arr={1,2,3,4,5,6,7};
        One(arr);
    }
    
}
