class Test
{
  int i ;
  void SetValue(int i){
    this.i = i;
  }
  void show(){
    System.out.println(i);
  }
}


public class Thiskey {
    public static void main(String[] args) {
        Test obj = new Test();
        //obj.SetValue(10);
        obj.show();
    }
    
}
