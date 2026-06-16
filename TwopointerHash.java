import java.util.HashMap;
public class TwopointerHash {
    public static void main(String[] args){
        int n=5;
        int target=10;
        int[] arr={2,1,3,4,6};
        //using hashmap
        HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();
        for(int i=0;i<n;i++){
            int complement=target-arr[i];
            if(map.containsKey(complement)){//present or not
                System.out.println(map.get(complement)+" "+i);//extract
                break;
            }
            map.put(arr[i],i);//insert
        }
    }
    
}
