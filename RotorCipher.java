import java.util.*;

class Rotor {
    private char[] wiring;
    private int position;

    public Rotor(String wiring) {
        this.wiring = wiring.toCharArray();
        this.position = 0;
    }

    // Forward substitution (encryption)
    public char forward(char c) {
        int index = (c - 'A' + position) % 26;
        return wiring[index];
    }

    // Backward substitution (decryption)
    public char backward(char c) {
        int index = new String(wiring).indexOf(c);
        index = (index - position + 26) % 26;
        return (char) ('A' + index);
    }

    // Rotate rotor by 1
    public void rotate() {
        position = (position + 1) % 26;
    }

    // Check if rotor completed full rotation
    public boolean atFullRotation() {
        return position == 0;
    }

    // Reset rotor to initial position
    public void reset() {
        position = 0;
    }
}

public class RotorCipher {
    private List<Rotor> rotors;

    public RotorCipher(List<Rotor> rotors) {
        this.rotors = rotors;
    }

    // Rotate rotors after encrypt/decrypt a character
    private void rotateRotors() {
        rotors.get(0).rotate(); // First rotor always rotates
        for (int i = 0; i < rotors.size() - 1; i++) {
            if (rotors.get(i).atFullRotation()) {
                rotors.get(i + 1).rotate();
            }
        }
    }

    // Encrypt plaintext
    public String encrypt(String text) {
        text = text.toUpperCase();
        StringBuilder cipher = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (!Character.isLetter(c)) continue;
            char temp = c;
            for (Rotor r : rotors) {
                temp = r.forward(temp);
            }
            cipher.append(temp);
            rotateRotors(); 
        }
        return cipher.toString();
    }


    public String decrypt(String cipher) {
        cipher = cipher.toUpperCase();
        StringBuilder plain = new StringBuilder();
        for (char c : cipher.toCharArray()) {
            char temp = c;
            for (int i = rotors.size() - 1; i >= 0; i--) {
                temp = rotors.get(i).backward(temp);
            }
            plain.append(temp);
            rotateRotors(); 
        }
        return plain.toString();
    }

    
    public void resetRotors() {
        for (Rotor r : rotors) r.reset();
    }

   
    public static void main(String[] args) {
        //                           ABCDEFGHIJKLMNOPQRSTUVWXYZ
        Rotor r1 = new Rotor("EKMFLGDQVZNTOWYHXUSPAIBRCJ");
        //                           ABCDEFGHIJKLMNOPQRSTUVWXYZ
        Rotor r2 = new Rotor("AJDKSIRUXBLHWTMCQGZNPYFVOE");
        //                           ABCDEFGHIJKLMNOPQRSTUVWXYZ
        Rotor r3 = new Rotor("BDFHJLCPRTXVZNYEIWGAKMUSQO");

        List<Rotor> rotorList = Arrays.asList(r1, r2, r3);
        RotorCipher machine = new RotorCipher(rotorList);

        
        // String plain1 = "AAA";
        // String cipher1 = machine.encrypt(plain1);
        // System.out.println("Plain Text  : " + plain1);
        // System.out.println("Cipher Text : " + cipher1);

        // machine.resetRotors(); // reset for decryption
        // String decrypted1 = machine.decrypt(cipher1);
        // System.out.println("Decrypted Text: " + decrypted1);

        // System.out.println();

        
        machine.resetRotors();
        String plain2 = "ABC";
        String cipher2 = machine.encrypt(plain2);
        System.out.println("Plain Text  : " + plain2);
        System.out.println("Cipher Text : " + cipher2);

        machine.resetRotors();
        String decrypted2 = machine.decrypt(cipher2);
        System.out.println("Decrypted Text: " + decrypted2);
    }
}