package common;

public class utilities {
    /**
     * Convert an array to a string
     * @param arr the array to be converted
     * @return the string representation of the array
     */
    public static String arrayToString(int[] arr){
        StringBuilder sb = new StringBuilder();
        for (int element : arr) {
            sb.append(element).append(" ");
        }
        return sb.toString();
    }
}
