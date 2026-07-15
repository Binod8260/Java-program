public class From {

    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Binod");
        // System.out.println(sb.capacity());
        // System.out.println(sb);
        sb.append("Suni");
        sb.deleteCharAt(3);
        sb.setLength(30);
        // System.out.println(sb.capacity());
        System.out.println(sb);

    }
    
}
