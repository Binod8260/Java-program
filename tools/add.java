
package tools;
class Calculator
{
    public int add(int n1,int n2,int n3){
        return n1 + n2 + n3;
    }
}
public class add {
    public static void main(String[] args) {
        Demo obj1 = new Demo();
        Calculator obj = new Calculator();
        int r = obj.add(4,5,6);
        System.out.println(r);
    }
    
}
