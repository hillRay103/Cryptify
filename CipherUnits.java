public class CipherUnits {

    // -------------------- Caesar Cipher --------------------

    public static String encryptCaesar(String message, int key) {
        StringBuilder result = new StringBuilder();
        message = message.toLowerCase();

        for (char ch : message.toCharArray()) {
            if (Character.isLetter(ch)) {
                char shifted = (char) (((ch - 'a' + key) % 26) + 'a');
                result.append(shifted);
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    public static String decryptCaesar(String message, int key) {
        return encryptCaesar(message, 26 - (key % 26));
    }

    // -------------------- Vigenère Cipher --------------------

    public static String encryptVigenere(String message, String keyword) {
        StringBuilder result = new StringBuilder();
        message = message.toLowerCase();
        keyword = keyword.toLowerCase();

        int keywordIndex = 0;
        for (char ch : message.toCharArray()) {
            if (Character.isLetter(ch)) {
                int keyChar = keyword.charAt(keywordIndex % keyword.length()) - 'a';
                char encrypted = (char) (((ch - 'a' + keyChar) % 26) + 'a');
                result.append(encrypted);
                keywordIndex++;
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    public static String decryptVigenere(String message, String keyword) {
        StringBuilder result = new StringBuilder();
        message = message.toLowerCase();
        keyword = keyword.toLowerCase();

        int keywordIndex = 0;
        for (char ch : message.toCharArray()) {
            if (Character.isLetter(ch)) {
                int keyChar = keyword.charAt(keywordIndex % keyword.length()) - 'a';
                char decrypted = (char) (((ch - 'a' - keyChar + 26) % 26) + 'a');
                result.append(decrypted);
                keywordIndex++;
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    // -------------------- XOR Cipher --------------------

    public static String encryptXOR(String message, char key) {
        StringBuilder result = new StringBuilder();
        for (char ch : message.toCharArray()) {
            char xorChar = (char) (ch ^ key);
            result.append(xorChar);
        }
        return result.toString();
    }

    public static String decryptXOR(String message, char key) {
        return encryptXOR(message, key); // Same operation for XOR
    }
}

