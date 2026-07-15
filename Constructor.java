// public class Constructor {

//     public Constructor(){
//        // System.out.println("i am constructor");
//        int r = 4;
//        String s = "binmnhjg";
//        System.out.println(r);
//     }
//     public static void main(String[] args) {
//         Constructor obj = new Constructor();
//       // new Constructor();
      
//     }
// }

public class Constructor {
    String name;
    int rollno;
    public Constructor(String m, int j){
        name  = m;
        rollno = j;
 System.out.println(name + " : " + rollno + " ");
    }

    public static void main(String[] args) {
        Constructor obj1 = new Constructor("binod", 10);
        Constructor obj2 = new Constructor("suni", 12);
    
        
    }
}



// public class Constructor {
//     String name;
//     int rollno;

//     void setvalue(String m, int j) {
//         name = m;
//         rollno = j;
//         System.out.println(name + " : " + rollno + " ");
//     }

//     public static void main(String[] args) {
//         Constructor obj1 = new Constructor();
//         Constructor obj2 = new Constructor();
//         obj1.setvalue("Binod", 25);

    
//     }
// }
