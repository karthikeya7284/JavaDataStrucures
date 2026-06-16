 class Constructorss {

    // Fields must be declared
    String name;
    String email;
    String coursename;

    // Constructor
    Constructorss(String name, String email, String coursename) {
        this.name = name;
        this.email = email;
        this.coursename = coursename;
        System.out.println("nannu pilichaaru"); // optional message
    }

    // Method to display data
    public void data() {
        System.out.println("Name       : " + this.name);
        System.out.println("Email      : " + this.email);
        System.out.println("CourseName : " + this.coursename);
    }

    // Main method
    public static void main(String[] args) {
        Constructorss m = new Constructorss("Karthik", "karthikeya7777", "Python");
        m.data();
    }
}
