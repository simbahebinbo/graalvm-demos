import lombok.NonNull;
import lombok.experimental.UtilityClass;

@UtilityClass
public class HelloWorld {
    public static void main(String[] args) {
        String str = "Native Image is awesome";
        String reversed = reverseString(str);
        System.out.println("The string is: " + str);
        System.out.println("The reversed string is: " + reversed);
    }

    public static String reverseString(@NonNull String str) {
        if (str.isEmpty()) {
            return str;
        }
        return reverseString(str.substring(1)) + str.charAt(0);
    }
}
