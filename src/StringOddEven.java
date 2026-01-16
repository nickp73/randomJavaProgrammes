public class StringOddEven {
    public static void main(String[] args) {
        int count = 1;
        int maxCount = 40;
        String output = "";
        while (count <= maxCount) {
            output += (count % 2 == 0 ? "even"  : "odd" ) + ",";
            count++;
        }
        System.out.println(output);
    }
}
