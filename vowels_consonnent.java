import java.util.Scanner;
public class vowels_consonnent {

    static void countVowelsAndConsonants(String text) {
        int vowels = 0;
        int consonant = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            }
            else if(ch!= ' '){
                consonant++;
            }
        }
        System.out.print("vowels: "+vowels+ "\tConsonant: "+consonant);
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your book title: ");
        String text= sc.nextLine();
        countVowelsAndConsonants(text);
    }
}