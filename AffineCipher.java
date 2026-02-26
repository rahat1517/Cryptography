import java.util.Scanner;

public class AffineCipher {

    
    static int gcd(int a, int b) {
        if (b == 0){
            return a;
        } 
        return gcd(b, a % b);
    }

    
    static int modInverse(int a, int m){

        a = a % m;
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1)
                return x;
        }
        return -1; 
    }

   
    static String encrypt(String text, int a, int b) {
        StringBuilder result = new StringBuilder();

        for (char ch : text.toUpperCase().toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') {
                int x = ch - 'A';
                int e = (a * x + b) % 26;
                result.append((char) (e + 'A'));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    
    static String decrypt(String text, int a, int b) {
        StringBuilder result = new StringBuilder();
        int a_inv = modInverse(a, 26);

        if (a_inv == -1) {
            return "Error: 'a' has no modular inverse. Choose valid a.";
        }

        for (char ch : text.toUpperCase().toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') {
                int y = ch - 'A';
                int d = (a_inv * (y - b + 26)) % 26;
                result.append((char) (d + 'A'));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    
    static void attack(String cipher) {
        System.out.println("\n=== Affine Cipher Brute-Force Attack ===");

        for (int a = 1; a < 26; a++) {
            if (gcd(a, 26) != 1) 
                continue; 

            for (int b = 0; b < 26; b++) {
                String attempt = decrypt(cipher, a, b);
                System.out.println("a=" + a + ", b=" + b + " → " + attempt);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Encrypt\n2. Decrypt\n3. Attack");
        System.out.print("Choose option: ");
        int op = sc.nextInt();
        sc.nextLine();

        if (op == 1) {
            System.out.print("Enter plaintext: ");
            String pt = sc.nextLine();

            System.out.print("Enter key a (must be coprime with 26): ");
            int a = sc.nextInt();

            System.out.print("Enter key b: ");
            int b = sc.nextInt();

            if (gcd(a, 26) != 1) {
                System.out.println("Invalid key 'a'! It must be coprime with 26.");
                return ;
            }

            System.out.println("Encrypted: " + encrypt(pt, a, b));
        }

        else if (op == 2) {
            System.out.print("Enter ciphertext: ");
            String ct = sc.nextLine();

            System.out.print("Enter key a: ");
            int a = sc.nextInt();

            System.out.print("Enter key b: ");
            int b = sc.nextInt();

            System.out.println("Decrypted: " + decrypt(ct, a, b));
        }

        else if (op == 3) {
            System.out.print("Enter ciphertext to attack: ");
            String ct = sc.nextLine();
            attack(ct);
        }

        else {
            System.out.println("Invalid option!");
        }
        sc.close();
    }
    
}
