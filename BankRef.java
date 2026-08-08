import java.util.Scanner;

public class BankRef {

    static String normalizeReference(String raw) {
        raw = raw.trim();
        return raw.substring(0, 3).toUpperCase() + raw.substring(3);
    }

    static String validateAndFormat(String ref) {
        if (ref.length() != 14)
            return "Invalid: wrong length";

        for (int i = 0; i < 3; i++) {
            if (!Character.isLetter(ref.charAt(i)))
                return "Invalid: bank code must be 3 letters";
        }

        for (int i = 3; i < 14; i++) {
            if (!Character.isDigit(ref.charAt(i)))
                return "Invalid: body must contain digits";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[").append(ref.substring(0, 3)).append("] ");
        sb.append("DATE: ").append(ref.substring(3, 9));
        sb.append(" | SEQ: ").append(ref.substring(9));

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String raw = sc.nextLine();
        String ref = normalizeReference(raw);

        System.out.println(validateAndFormat(ref));
    }
}