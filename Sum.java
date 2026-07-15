class ABC
{
    public void show(){
        System.out.println("show from class ABC");
    }
}
class XYZ extends ABC{
    public void display(){
        System.out.println("Display from class XYZ");
    }
}
class Third extends XYZ{
 public void show(){
        System.out.println("show from class Third");
    }
}

public class Sum {
   public static void main(String[] args) {
    Third obj = new Third();
    obj.show();
   }
    
}
