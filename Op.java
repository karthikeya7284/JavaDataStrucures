public class Op {
    
    public static void main(String[] args) {

        String[] details = {
            "Karthik karthik@gmail.com 103"};

        for (String s : details) {

            String[] parts = s.split(" ");

            System.out.println("Name   : " + parts[0]);
            System.out.println("Email  : " + parts[1]);
            System.out.println("courseid : " + parts[2]);
            System.out.println("------------------");
        }
    }
}

    

