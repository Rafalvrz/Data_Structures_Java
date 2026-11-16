package com.dsa.SolveBox;

/**
 * #String Rotation:Assume you have a method isSubstring which checks if one word is a substring of another.
 * <p>
 * Given two strings, sl and s2, write code to check if s2 is a rotation of sl using only one call to isSubstring
 * (e.g., "waterbottle" is a rotation of"erbottlewat").
 * <p>
 * wat erbottle
 * erbottle wat
 */

public class IsSubstring {
    public static void main(String[] args) {
        String s1 = "waterbottle";
        String s2 = "erbottlewat";
        System.out.println("Is " + s2 + " a rotation of " + s1 + "? >>> : " + isRotation(s1, s2));
    }

    public static boolean isRotation(String s1, String s2) {
        if (s1.length() == s2.length()) {
            String AllStr = s1 + s1;
            if (isSubstring(AllStr, s2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isSubstring(String s1, String s2) {
        return (s1+s1).contains(s2);
    }
       /* int lastStartIndex = s1.length() - s2.length();

        for (int i = 0; i <= lastStartIndex; i++) {
            boolean match = true;
            for (int j = 0; j < s2.length(); j++) {
                if (s1.charAt(i + j) != s2.charAt(j)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        return false;
    }*/
}
