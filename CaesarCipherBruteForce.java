import java.util.Scanner;

public class CaesarCipherBruteForce {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter plaintext (a-z only): ");
        String plaintext = sc.nextLine().toLowerCase();

        
        System.out.print("Enter key (shift): ");
        int key = Integer.parseInt(sc.nextLine().trim());

        
        String cipher = "";
        for (int i = 0; i < plaintext.length(); i++) {
            char ch = plaintext.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                int val = ch - 'a';
                int encVal = (val + key) % 26;
                if (encVal < 0) encVal += 26;
                cipher += String.format("%02d", encVal) + " ";
            }
        }
        cipher = cipher.trim();
        System.out.println("\nCiphertext (numeric values 00..25): " + cipher);

        
        String decrypted = "";
        String[] tokens = cipher.split(" ");
        for (String tok : tokens) {
            int val = Integer.parseInt(tok);
            int decVal = (val - key + 26) % 26;
            decrypted += (char) ('a' + decVal);
        }
        System.out.println("Decrypted plaintext with key " + key + ": " + decrypted);

        
        System.out.println("\nBrute-force results (all possible shifts 0-25):");
        for (int shift = 0; shift < 26; shift++) {
            String attempt = "";
            for (String tok : tokens) {
                int val = Integer.parseInt(tok);
                int decVal = (val - shift + 26) % 26;
                attempt += (char) ('a' + decVal);
            }
            System.out.println("Shift " + shift + ": " + attempt);
        }

        sc.close();
    }
}

