
    class Test{
        static void display(){
            System.out.println("1");
        }
        public static void main(String[] args) {
            display();
            Xyz.show();
            Bin.hii();
        
        }
    }
    class Xyz{
        static void show(){
            System.err.println("2");
        } 
    }

    class Bin{
       static void hii(){
            System.out.println("3");
        }
    }

