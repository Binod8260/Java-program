// class A{
//     public void show(){
//         System.out.println("i am binod");
//     }
//     public void config(){
//         System.out.println("i love suni");
//     }
// }
// class B extends A{
//    public void show(){
//     System.out.println("i am suni");
//    }
// }


// public class Overriding {
//     public static void main(String[] args) {
//         B obj = new B();
//         obj.show();
//         obj.config();
//     }
// }


class A{
    public int Add(int m, int n){
        return m + n;
    }
}

class B extends A{
    public int Add(int m, int n){
        return  m + n + 1;
    }
}


public class Overriding
{
    public static void main(String[] args) {
        
    
    B obj = new B();
    float r = obj.Add(3,4);
    System.out.println(r);

    }
}
