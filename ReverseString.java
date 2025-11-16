public class ReverseString {
    public static void main(String[] args) {

        String Value = StringReverse("Ollena");
        System.out.println(Value);

    }

    public static String StringReverse(String str) {

        String NewStr = str.toUpperCase();
        String rev = "";
        int count = 0;

        // First, manually count the length
        for (char c : NewStr.toCharArray()) {
            count++;
        }

        // Now reverse using the counted length
        for (int i = count - 1; i >= 0; i--) {
            rev = rev + NewStr.charAt(i);
        }

        return rev;
    }
}