package com.example.androidstudio2dgamedevelopment;

/** Text shown on a tile for its value index n (the tile represents 2^n). */
final class TileLabels {

    // Binary-style SI prefixes: each step is a factor of 2^10 (~1000)
    private static final String[] VALUE_PREFIXES = {"k", "M", "G", "T", "P", "E", "Z", "Y", "R", "Q"};
    private static final int FIRST_LETTER_VALUE = (VALUE_PREFIXES.length + 1) * 10;

    private TileLabels() {
    }

    static String forValue(int val) {
        if (val < 0) {
            return ""; // empty cell or joker stone
        }
        if (val >= FIRST_LETTER_VALUE) {
            return letters(val - FIRST_LETTER_VALUE);
        }
        String number = Integer.toString(1 << (val % 10));
        return val < 10 ? number : number + VALUE_PREFIXES[val / 10 - 1];
    }

    /** 0 -> AA, 1 -> AB, ..., 25 -> AZ, 26 -> BA, ..., 675 -> ZZ, 676 -> AAA, ... */
    private static String letters(int index) {
        StringBuilder sb = new StringBuilder();
        // Offset by 26 to skip the single-letter labels, which look like SI prefixes.
        for (int n = index + 26; n >= 0; n = n / 26 - 1) {
            sb.append((char) ('A' + n % 26));
        }
        return sb.reverse().toString();
    }
}
