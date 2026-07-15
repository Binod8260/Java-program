class Parent
{
    void eyescolour(){
        System.out.println("Eye color is brown");
    }
}
class Child extends Parent {

}

public class Inheritance {
    public static void main(String[] args) {
        Child c = new Child();
        c.eyescolour();
    }
}
