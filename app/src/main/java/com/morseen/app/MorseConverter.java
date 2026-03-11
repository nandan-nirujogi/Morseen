package com.morseen.app;

import java.util.HashMap;
import java.util.Map;

public class MorseConverter {

    private static final Map<String, String> MORSE_TO_TEXT = new HashMap<>();
    private static final Map<String, String> TEXT_TO_MORSE = new HashMap<>();

    static {
        // Alphabet
        addMapping("A", ".-");
        addMapping("B", "-...");
        addMapping("C", "-.-.");
        addMapping("D", "-..");
        addMapping("E", ".");
        addMapping("F", "..-.");
        addMapping("G", "--.");
        addMapping("H", "....");
        addMapping("I", "..");
        addMapping("J", ".---");
        addMapping("K", "-.-");
        addMapping("L", ".-..");
        addMapping("M", "--");
        addMapping("N", "-.");
        addMapping("O", "---");
        addMapping("P", ".--.");
        addMapping("Q", "--.-");
        addMapping("R", ".-.");
        addMapping("S", "...");
        addMapping("T", "-");
        addMapping("U", "..-");
        addMapping("V", "...-");
        addMapping("W", ".--");
        addMapping("X", "-..-");
        addMapping("Y", "-.--");
        addMapping("Z", "--..");

        // Numbers
        addMapping("1", ".----");
        addMapping("2", "..---");
        addMapping("3", "...--");
        addMapping("4", "....-");
        addMapping("5", ".....");
        addMapping("6", "-....");
        addMapping("7", "--...");
        addMapping("8", "---..");
        addMapping("9", "----.");
        addMapping("0", "-----");

        // Common symbols
        addMapping(".", ".-.-.-");
        addMapping(",", "--..--");
        addMapping("?", "..--..");
        addMapping(" ", " "); // Word boundary
    }

    private static void addMapping(String text, String morse) {
        MORSE_TO_TEXT.put(morse, text);
        TEXT_TO_MORSE.put(text, morse);
    }

    public static String toText(String morseCode) {
        if (morseCode == null || morseCode.trim().isEmpty()) return "";
        
        StringBuilder result = new StringBuilder();
        // Assume '/' or '   ' as word separator, and ' ' as letter separator
        String[] words = morseCode.trim().split("   "); // Standard is 7 units (treated as 3 spaces here for simplicity)
        
        for (String word : words) {
            String[] letters = word.split(" ");
            for (String letter : letters) {
                String translated = MORSE_TO_TEXT.get(letter);
                if (translated != null) {
                    result.append(translated);
                } else if (!letter.isEmpty()) {
                    result.append("?"); // Unknown char
                }
            }
            result.append(" ");
        }
        return result.toString().trim();
    }

    public static String toMorse(String text) {
        if (text == null || text.trim().isEmpty()) return "";
        
        StringBuilder result = new StringBuilder();
        String upperText = text.toUpperCase();
        
        for (int i = 0; i < upperText.length(); i++) {
            char c = upperText.charAt(i);
            String translated = TEXT_TO_MORSE.get(String.valueOf(c));
            if (translated != null) {
                result.append(translated).append(" ");
            } else if (c == ' ') {
                result.append("  "); // Extra space for word boundary
            }
        }
        return result.toString().trim();
    }
}
