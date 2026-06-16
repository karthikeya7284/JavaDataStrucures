 class StringCharAtExample {
    public static void main(String[] args) {

        String s = "SWIGGY-HYD-4598";
       
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());
        System.out.println(s.replace("G", "#"));
        String sub = s.substring(7, 12); // Extracts "World"
        System.out.println(sub); 
        
    }
}
