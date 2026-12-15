public class replace {
    public static void main(String[] args) {
        String str="python Java ABC";

        String result1 = str.replace("Java","Python");
        String result2 = str.replaceFirst("Java","Python");
        String result3 = str.replaceAll("Java","Python");

        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);

    }
}