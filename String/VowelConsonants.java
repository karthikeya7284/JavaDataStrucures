package String;
public class VowelConsonants {
    public static void main(String[] args) {
        String s="sdjfkkdajsjka";
        String vowel="";
        String consonant="";
        for(int i=0;i<s.length();i++){
            char c = Character.toLowerCase(s.charAt(i));//
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
                vowel+=c;
            }else{
                consonant+=c;
            }
           
        }
System.out.println(vowel);
System.out.println(consonant);
    }
    
}
