package AndroidCourse.Lesson4.Reverse;
//
public class Method {
    public static String reverseWordOrder(String text) {
        StringBuilder result = new StringBuilder();
        int end = text.length();

        while (end > 0) {
            if (text.charAt(end - 1) == ' ') {
                end--;
            } else {
                int start = end - 1;

                while (start > 0 && text.charAt(start - 1) != ' ') {
                    start--;
                }

                if (result.length() > 0) {
                    result.append(' ');
                }

                result.append(text, start, end);
                end = start;
            }
        }

        return result.toString();
    }
}
