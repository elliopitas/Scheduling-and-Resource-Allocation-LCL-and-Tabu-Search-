package common;

public class utilities {
    public static String arrayToString(int[] arr){
        StringBuilder sb = new StringBuilder();
        for (int element : arr) {
            sb.append(element).append(" ");
        }
        return sb.toString();
    }
}
