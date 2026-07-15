



public class ThisDemo {
//     void display(){
//         System.out.println("hello");
//     }
//     void show(){
//         this.display(); // display in this time compiler add ths keyword
//     }

//     public static void main(String[] args) {
//         ThisDemo td = new ThisDemo();
//         td.show();
//     }
// }


   ThisDemo(){
    System.out.println("no arr constructor");
  }
  ThisDemo(int a){
    //this();
    System.out.println("parameterised constructor");
  }

  public static void main(String[] args) {
     ThisDemo td = new ThisDemo(10);
  }

}

// void m1(ThisDemo td){
//     System.out.println("i am in m1 method");
// }

// void m2(){
//     m1(this);
// }

// public static void main(String[] args) {
//      ThisDemo td = new ThisDemo();
//      td.m2();
// }

//}
// int r = 7;
// ThisDemo m1(){
//     return this;
// }
// public static void main(String[] args) {
    
//  ThisDemo td = new ThisDemo();
//  td.m1();
// }


// }
