public class StringBufferDemo {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Aman");

        System.out.println(sb.capacity());
        System.out.println(sb.length());
        sb.append("Shah");
        System.out.println(sb);
        sb.deleteCharAt(2);
        sb.insert(0, "Java");
        String str = sb.toString();
        System.out.println(str);
        sb.setLength(20);
        sb.ensureCapacity(100);
    }
}
