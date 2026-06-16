public class Const {
    //cureeent class variables
    //cls level creation 
    int a=11;
    int b=21;
    public Const(int a , int b ){//a,b are parameters
        System.out.println(a+" "+b);//100,250
        System.out.println(this.a+" <> "+this.b);//this is used accessing the current cls variables
    }
    public static void main(String[] args) {
        Const obj1= new Const(100,250);
    }
    
}
