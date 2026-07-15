public class Construct {
    int no;


    public Construct(){
        System.out.println("Non-parameterised constructor");
    }

    public Construct(int n){
        System.out.println("No :" +n);
    }
    

    public static void main(String[] args) {
        Construct obj = new Construct();
        System.out.println(obj.no);
        Construct obj1 = new Construct(3);
    }
}
