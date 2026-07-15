enum Laptop
{
    Macbook(2000), XPS(2200), Surface, Thinkpad(1500);
    private int price;

    private Laptop(){
        price = 500;
    }
    private Laptop(int price){
        this.price = price;
    }
    public int getprice(){
        return price;
    }
    public void setprice(int price){
        this.price = price;
    }

}
public class enumcl {
    
    public static void main(String[] args) {
        // Laptop lap = Laptop.Macbook;
        // System.out.println(lap + " : " + lap.getprice());
        for(Laptop lap : Laptop.values()){
            System.out.println(lap+ " : " + lap.getprice());
        }
    }
}
