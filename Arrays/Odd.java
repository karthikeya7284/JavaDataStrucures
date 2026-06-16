class Odd{
    public static int [] Even(int [] arr){
        int pos=0;
        int neg=1;
        int n=arr.length;
        int res [] = new int[n];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                res[pos]=arr[i];
                pos+=2;
            }else{
                res[neg]=arr[i];
                neg+=2;
            }
            return [] res
        }
    }
    public static void main(String[] args){
        int [] arr= {2,-1,3,-4};
        //how to create an object to a class 
        Srav=Odd(arr);
        
        System.out.println("the result is "+ans);
    }
    
}