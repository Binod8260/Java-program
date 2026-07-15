class Test{
    Test(ThisDemo td){
//         System.out.println("Test class constructor");
//     }
// }


// public class ThisDemo2 {
//     void m1()
//     {
//         Test t = new Test(null);
//     }
//     public static void main(String[] args) {
//          ThisDemo2 td = new ThisDemo2();
//          td.m1();
//     }
// }



public class ThisDemo2 {
  int r = 2;
   ThisDemo m1(){
    return this;
   }

}