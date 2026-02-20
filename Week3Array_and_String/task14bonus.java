package Week3Array_and_String;

public class task14bonus {
    
    public class SubstringOccurrences {

    // method that prints substrings and returns their count
    public static int countCommonSubstrings(String s1, String s2) {

        int minLength = Math.min(s1.length(), s2.length());
        int count = 0;
        int i = 0;

        while (i < minLength) {

            // start matching when characters are equal
            if (s1.charAt(i) == s2.charAt(i)) {

                StringBuilder substring = new StringBuilder();

                // collect continuous matching characters
                while (i < minLength &&
                       s1.charAt(i) == s2.charAt(i)) {

                    substring.append(s1.charAt(i));
                    i++;
                }

                // print found substring
                System.out.println(substring.toString());
                count++;
            } else {
                i++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        String str1 = "abcdefg";
        String str2 = "abcxxfga";

        int result = countCommonSubstrings(str1, str2);

        System.out.println("Number of common substrings: " + result);
    }
}
}
