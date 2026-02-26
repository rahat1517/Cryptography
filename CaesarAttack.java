import java.util.*;

public class CaesarAttack{

  
    static double[] EN_FREQ = {
            8.167, 1.492, 2.782, 4.253, 12.702, 2.228,
            2.015, 6.094, 6.966, 0.153, 0.772, 4.025,
            2.406, 6.749, 7.507, 1.929, 0.095, 5.987,
            6.327, 9.056, 2.758, 0.978, 2.360, 0.150,
            1.974, 0.074
    };

    
    static String clean(String text) {
        return text.replaceAll("[^A-Za-z]", "").toUpperCase();
    }

    
    static String decrypt(String text, int shift) {
        StringBuilder sb = new StringBuilder();
        shift = shift % 26;

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char p = (char) ((c - 'A' - shift + 26) % 26 + 'A');
                sb.append(p);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    
    static double[] getFreq(String text) {
        double[] count = new double[26];
        int total = 0;

        for (char c : text.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                count[c - 'A']++;
                total++;
            }
        }

        for (int i = 0; i < 26; i++)
            count[i] = (count[i] / total) * 100;

        return count;
    }

    
    static double chiSquare(double[] observed) {
        double score = 0;
        for (int i = 0; i < 26; i++) {
            double diff = observed[i] - EN_FREQ[i];
            score += (diff * diff) / (EN_FREQ[i] + 0.0001);
        }
        return score;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Caesar-encrypted ciphertext:");
        String cipher = sc.nextLine().toUpperCase();

        String cleaned = clean(cipher);

        double bestScore = Double.MAX_VALUE;
        int bestShift = 0;
        String bestPlain = "";

        
        for (int shift = 0; shift < 26; shift++) {
            String decrypted = decrypt(cleaned, shift);
            double[] freq = getFreq(decrypted);
            double score = chiSquare(freq);

            if (score < bestScore) {
                bestScore = score;
                bestShift = shift;
                bestPlain = decrypted;
            }
        }

        System.out.println("\n=======================");
        System.out.println(" Best Guess:");
        System.out.println("=======================");
        System.out.println("Detected Shift: " + bestShift);
        System.out.println("Decrypted Text:");
        System.out.println(bestPlain);
    }
}
