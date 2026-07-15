package tools;
class Computer
{
    public void playMusic(){
        System.out.println("Music playing..");
    }
    public String getMcAPen(int cost){
        if(cost >= 10)
            return "pen";
        else
            return "nothing";
    }
}

public class Demo {
    public static void main(String a[]) {
        Computer obj = new Computer();
        obj.playMusic();
        String str = obj.getMcAPen( 2);
        System.out.println(str);
    }
}
