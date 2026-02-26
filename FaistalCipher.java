public class FaistalCipher {

   
    private static String roundFunction(String right, String key) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < right.length(); i++) {
            result.append(right.charAt(i) ^ key.charAt(i));
        }
        return result.toString();
    }

    
    private static String xor(String a, String b) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < a.length(); i++) {
            result.append(a.charAt(i) ^ b.charAt(i));
        }
        return result.toString();
    }

   
    public static String encrypt(String plaintext, String[] keys) {
        int mid = plaintext.length() / 2;
        String left = plaintext.substring(0, mid);
        String right = plaintext.substring(mid);

        for (String key : keys) {
            String newLeft = right;
            String fOutput = roundFunction(right, key);
            String newRight = xor(left, fOutput);

            left = newLeft;
            right = newRight;
        }
        return left + right;
    }

    
    public static String decrypt(String ciphertext, String[] keys) {
        int mid = ciphertext.length() / 2;
        String left = ciphertext.substring(0, mid);
        String right = ciphertext.substring(mid);

        for (int i = keys.length - 1; i >= 0; i--) {
            String newRight = left;
            String fOutput = roundFunction(left, keys[i]);
            String newLeft = xor(right, fOutput);

            left = newLeft;
            right = newRight;
        }
        return left + right;
    }

    
    public static void main(String[] args) {
        String plaintext = "1100110011001100";

        String[] keys = {
            "10101010",
            "01010101",
            "11110000"
        };

        String cipher = encrypt(plaintext, keys);
        String decrypted = decrypt(cipher, keys);

        System.out.println("Plaintext : " + plaintext);
        System.out.println("Encrypted : " + cipher);
        System.out.println("Decrypted : " + decrypted);
    }

}