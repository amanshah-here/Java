public class unary {
    public static void main(String[] args) {
        int num = 8;

        System.out.println(num);

        num++;
        System.out.println(num);

        num--;
        System.out.println(num);

        ++num;
        System.out.println(num);

        --num;
        System.out.println(num);
        

        int result = ++num;
        System.out.println(result);
        
        System.out.println("Num: " + num);
        
        result = num++;
        System.out.println(result);
    
    }
}
 