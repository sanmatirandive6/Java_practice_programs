public class Palindrome {

    public static void main(String[] args) {

        String str = "test";
        String res = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            res = res + str.charAt(i);
        }

        if (str.equals(res)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}
