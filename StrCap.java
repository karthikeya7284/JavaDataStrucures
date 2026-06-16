public class StrCap {
    public static void main(String[] args) {
        String txt="hi hello mannn";
        String word[]=txt.split(" ");
        StringBuffer sb=new StringBuffer();
        for(int i=0;i<txt.length();i++){
            String word=words[i];
            sb.append(word.substring(0,1).toUpperCase());
            sb.append(word.substring(0,1).toLowerCase());
            sb.append(" ");
        }
        System.out.println("Capitalize each word "+sb);
    }
    
}
