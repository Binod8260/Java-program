class Mobile
{
    String brand;
    int price;
   static String name;

public void show(){
    System.out.println(brand + " :" + price + " : " + name + "  : ");
}
}

public class Statvar {
    public static void main(String[] args) {
        Mobile ob1 = new Mobile();
        ob1.brand = "Apple";
        ob1.price = 1500;
        Mobile.name = "smartphone";


        Mobile ob2 = new Mobile();
        ob2.brand = "Nokia";
        ob2.price = 500;
        Mobile.name = "keypad";

        //ob1.name = "tablet";

        ob1.show();;
        ob2.show();
    }
}
