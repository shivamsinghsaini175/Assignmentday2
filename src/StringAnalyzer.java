public class StringAnalyzer {
    public static String reverseSentence(String sentence) {
        StringBuilder sb = new StringBuilder(sentence);
        return sb.reverse().toString();
    }

    public static void demonstrateStringMethods() {
        String s1 = "HDFC";
        String s2 = "hdfc";
        StringBuilder sb = new StringBuilder("HDFC");
        StringBuffer sbuf = new StringBuffer("HDFC");

        System.out.println("\nString vs StringBuilder vs StringBuffer Mutability:");
        System.out.println("String is immutable — changes create new objects.");
        System.out.println("StringBuilder and StringBuffer are mutable — can be modified in-place.");

        System.out.println("\nUsing charAt(), substring(), indexOf(), equals(), compareTo():");
        System.out.println("charAt(2) of s1: " + s1.charAt(2));
        System.out.println("substring(1,3) of s1: " + s1.substring(1,3));
        System.out.println("indexOf('F') in s1: " + s1.indexOf('F'));
        System.out.println("s1.equals(s2): " + s1.equals(s2));
        System.out.println("s1.compareTo(\"HDFC\"): " + s1.compareTo("HDFC"));
    }
}
