public class Toggle {
    public static void main(String[] args) {
        //convert string to char array
        String txt = "paSUmARtHI";
        //confuse bw the uppercase letter and lower ones .toCharArray capital 'C' , capital 'A'
        char charArr[] = txt.toCharArray();
        String result="";//to store the output
        for(int i =0;i<charArr.length;i++){
            if(Character.isUpperCase(charArr[i])){
                result+=Character.toLowerCase(charArr[i]);
            }else if (Character.isLowerCase(charArr[i])){
                result+=Character.toUpperCase(charArr[i]);
            }else{
                result+=charArr[i];
            }
        }
        System.out.println(result);
    }
    
}
