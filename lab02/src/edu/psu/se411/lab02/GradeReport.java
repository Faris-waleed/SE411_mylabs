package edu.psu.se411.lab02;

import java.util.Locale;

public class GradeReport {
    private static class ParseGrade implements Transformer<String, Pair<String, Integer>> {
        @Override
        public Pair<String, Integer> transform(String line) {
            String[] parts = line.split(",");
            return Pair.of(parts[0].trim(), Integer.parseInt(parts[1].trim()));
        }
    }

    private static String letter(int grade) {
        if (grade >= 90) return "A";
        if (grade >= 80) return "B";
        if (grade >= 70) return "C";
        if (grade >= 60) return "D";
        return "F";
    }

    public static Pipeline<String, String> build() {
        return Pipeline.<String>start()
                .then(new ParseGrade())
                .then(pair -> pair.withSecond(letter(pair.getSecond())))
                .then(pair -> pair.getFirst().toUpperCase(Locale.ROOT) + ": " + pair.getSecond());
    }
}
