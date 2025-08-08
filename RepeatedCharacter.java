import java.util.*;

public class RepeatedCharacter {
    public static void main(String[] Aman) {
        String input = "amam";

        char[] str = input.toCharArray();
        Arrays.sort(str); 

        for (int i = 0; i < str.length; i++) {
            int count = 1;

            while (i + 1 < str.length && str[i] == str[i + 1]) {
                count++;
                i++; 
            }

            if (count > 1) {
                System.out.println(str[i] + " : " + count);
            }
        }
    }
}
