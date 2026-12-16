public class stringbuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("hi am sweetha");
        sb.append(" G");
        System.out.println("append:"+sb);
        sb.insert(2," I");
        System.out.println("insert:"+sb);
        sb.delete(0,2);
        System.out.println("delete:"+sb);
        sb.deleteCharAt(1);
        System.out.println("delete at particular index:"+sb);
        sb.replace(4,12," sweatha");
        System.out.println("replace:"+sb);
        int sb1= sb.length();
        System.out.println("length:"+sb1);
        char sb2= sb.charAt(6);
        System.out.println("accesing specific char:"+sb2);
        int sb3= sb.capacity();
        System.out.println("capacity:"+sb3);
        sb.setCharAt(5,'S');
        System.out.println("changing a char at specific index:"+sb);
        sb.reverse();
        System.out.println("reverse:"+sb);


    }
    
    
}
