public class MeThod {
    public static void main(String[] args) {
        print(5);
        print(999);
    }

static void print(int num)     {
    int sum=0;
    if(num>1){
        for(int i=0;i<num;i++){
            sum+=i;
        }
        System.out.println(sum);
    }
}
}