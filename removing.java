
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String str = sc.nextLine();
        int pos = str.lastIndexOf(" ");
        String result = str.substring(0, pos);

        System.out.println("Original Sentence: " + str);
        System.out.println("After Removing Last Word: " + result);

        sc.close();
    }
}
