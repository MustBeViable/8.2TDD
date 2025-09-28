package Task1;

public class PalindromeChecker {
    public boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        if (!str.isEmpty()) {
            StringBuilder backwards = new StringBuilder();
            str = str.toLowerCase().trim();
            StringBuilder strStripped = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char c = str.charAt(i);
                if (Character.isLetterOrDigit(c)) {
                    strStripped.append(c);
                }
            }
            for (int i = strStripped.length(); i > 0; i--) {
                backwards.append(strStripped.charAt(i - 1));
            }
            if (strStripped.toString().compareTo(backwards.toString()) == 0) {
                return true;
            } else {
                return false;
            }
        } return true;
    }
}
