class Parent{
    public void property(){
        System.out.println("land = 25, car = 36, Bike = 2");
        
    }
}
class pintu extends Parent{
    void work(){
        System.out.println("Exellent in Math");
    }
}

class chintu extends Parent{
    void work(){
        System.out.println("Swimmer");
    }
}

class kalia extends Parent{
    void work(){
        System.out.println("Loafer");
    }
}

public class Inherit {
    public static void main(String[] args) {
        kalia k = new kalia();
        k.property();
        k.work();
    }

}
