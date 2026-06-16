public class Arr{
    public static void main(String[] args){

    

int[] arr = {1,3,5,6,8};
int target = 5;

for (int i = 0; i < arr.length; i++) {
    for (int j = i + 1; j < arr.length; j++) {
        if (arr[i] + arr[j] == target) {
            System.out.println("Pair: " + arr[i] + ", " + arr[j]);
        }
    }
}
    }
} 
