package ai_supplementary;

import config_resources.config.Platform;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Comprehensive chatbot response validation system using multiple similarity metrics
 */
public class ChatbotResponseSimilarityValidator {

    // Validation result class
    public static class ValidationResult {
        private final String expected;
        private final String actual;
        private final double levenshteinSimilarity;
        private final double jaroWinklerSimilarity;
        private final double cosineSimilarity;
        private final double semanticSimilarity;
        private final double factualAccuracy;
        private final double overallScore;
        private final boolean passed;
        private final String feedback;

        public ValidationResult(String expected, String actual, double levenshtein,
                                double jaroWinkler, double cosine, double semantic,
                                double factual, double threshold) {
            this.expected = expected;
            this.actual = actual;
            this.levenshteinSimilarity = levenshtein;
            this.jaroWinklerSimilarity = jaroWinkler;
            this.cosineSimilarity = cosine;
            this.semanticSimilarity = semantic;
            this.factualAccuracy = factual;

            // Weighted scoring: prioritize semantic and factual accuracy
            this.overallScore = (levenshtein * 0.10) +
                    (jaroWinkler * 0.10) +
                    (cosine * 0.20) +
                    (semantic * 0.30) +
                    (factual * 0.30);

            this.passed = overallScore >= threshold;
            this.feedback = generateFeedback();
        }

        private String generateFeedback() {
            StringBuilder fb = new StringBuilder();
            fb.append(String.format("Overall Score: %.2f%%\n", overallScore * 100));
            fb.append(String.format("- Levenshtein Similarity: %.2f%%\n", levenshteinSimilarity * 100));
            fb.append(String.format("- Jaro-Winkler Similarity: %.2f%%\n", jaroWinklerSimilarity * 100));
            fb.append(String.format("- Cosine Similarity: %.2f%%\n", cosineSimilarity * 100));
            fb.append(String.format("- Semantic Similarity: %.2f%%\n", semanticSimilarity * 100));
            fb.append(String.format("- Factual Accuracy: %.2f%%\n", factualAccuracy * 100));
            fb.append(String.format("Status: %s\n", passed ? "PASSED" : "FAILED"));
            return fb.toString();
        }

        public double getOverallScore() { return overallScore; }
        public boolean isPassed() { return passed; }
        public String getFeedback() { return feedback; }

        @Override
        public String toString() {
            return String.format("ValidationResult{score=%.2f, passed=%s}",
                    overallScore * 100, passed);
        }
    }

    // Configuration class
    public static class ValidatorConfig {
        private double threshold = Platform.PlatformProperties.aiSimilarityThreshold;
        private boolean caseSensitive = false;
        private boolean ignoreWhitespace = true;
        private boolean ignorePunctuation = false;
        private boolean normalizeAbbreviations = true;

        public ValidatorConfig setThreshold(double threshold) {
            this.threshold = threshold;
            return this;
        }

        public ValidatorConfig setCaseSensitive(boolean caseSensitive) {
            this.caseSensitive = caseSensitive;
            return this;
        }

        public ValidatorConfig setIgnoreWhitespace(boolean ignoreWhitespace) {
            this.ignoreWhitespace = ignoreWhitespace;
            return this;
        }

        public ValidatorConfig setIgnorePunctuation(boolean ignorePunctuation) {
            this.ignorePunctuation = ignorePunctuation;
            return this;
        }

        public ValidatorConfig setNormalizeAbbreviations(boolean normalizeAbbreviations) {
            this.normalizeAbbreviations = normalizeAbbreviations;
            return this;
        }
    }

    private final ValidatorConfig config;

    // Common abbreviation mappings
    private static final Map<String, String> ABBREVIATION_MAP = new HashMap<>();
    static {
        // Countries
        ABBREVIATION_MAP.put("uae", "united arab emirates");
        ABBREVIATION_MAP.put("usa", "united states of america");
        ABBREVIATION_MAP.put("uk", "united kingdom");
        ABBREVIATION_MAP.put("us", "united states");
        ABBREVIATION_MAP.put("eu", "european union");

        // Common terms
        ABBREVIATION_MAP.put("mr", "mister");
        ABBREVIATION_MAP.put("mrs", "misses");
        ABBREVIATION_MAP.put("dr", "doctor");
        ABBREVIATION_MAP.put("prof", "professor");
        ABBREVIATION_MAP.put("etc", "etcetera");
        ABBREVIATION_MAP.put("vs", "versus");

        // Add more as needed
    }

    public ChatbotResponseSimilarityValidator(ValidatorConfig config) {
        this.config = config;
    }

    public ChatbotResponseSimilarityValidator() {
        this(new ValidatorConfig());
    }

    /**
     * Main validation method
     */
    public ValidationResult validate(String expected, String actual) {
        String procExpected = preprocess(expected);
        String procActual = preprocess(actual);

        double levenshtein = calculateLevenshteinSimilarity(procExpected, procActual);
        double jaroWinkler = calculateJaroWinklerSimilarity(procExpected, procActual);
        double cosine = calculateCosineSimilarity(procExpected, procActual);
        double semantic = calculateSemanticSimilarity(procExpected, procActual);
        double factual = calculateFactualAccuracy(procExpected, procActual);

        return new ValidationResult(expected, actual, levenshtein, jaroWinkler,
                cosine, semantic, factual, config.threshold);
    }

    /**
     * Batch validation for multiple test cases
     */
    public Map<String, ValidationResult> validateBatch(Map<String, String> testCases) {
        Map<String, ValidationResult> results = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : testCases.entrySet()) {
            String testName = entry.getKey();
            String[] responses = entry.getValue().split("\\|\\|");
            if (responses.length == 2) {
                results.put(testName, validate(responses[0].trim(), responses[1].trim()));
            }
        }
        return results;
    }

    /**
     * Normalize common abbreviations and variations
     */
    private String normalizeText(String text) {
        if (!config.normalizeAbbreviations) {
            return text;
        }

        String normalized = text.toLowerCase();

        // Remove content in parentheses (often contains abbreviations we want to ignore)
        normalized = normalized.replaceAll("\\([^)]*\\)", "");

        // Replace abbreviations with full forms
        for (Map.Entry<String, String> entry : ABBREVIATION_MAP.entrySet()) {
            String abbrev = entry.getKey();
            String full = entry.getValue();
            // Use word boundaries to match whole words only
            normalized = normalized.replaceAll("\\b" + Pattern.quote(abbrev) + "\\b", full);
        }

        // Normalize whitespace
        normalized = normalized.replaceAll("\\s+", " ").trim();

        return normalized;
    }

    /**
     * Preprocess text based on configuration
     */
    private String preprocess(String text) {
        if (text == null) return "";

        String processed = normalizeText(text);

        if (!config.caseSensitive) {
            processed = processed.toLowerCase();
        }

        if (config.ignoreWhitespace) {
            processed = processed.replaceAll("\\s+", " ").trim();
        }

        if (config.ignorePunctuation) {
            processed = processed.replaceAll("[^a-zA-Z0-9\\s]", "");
        }

        return processed;
    }

    /**
     * Extract key entities (dates, numbers) and compare directly
     * This helps catch factual accuracy even when wording differs
     */
    private double calculateFactualAccuracy(String s1, String s2) {
        // Extract dates (various formats)
        Pattern datePattern = Pattern.compile(
                "\\b\\d{1,2}[/-]\\d{1,2}[/-]\\d{2,4}\\b|" +  // 12/2/1971 or 12-2-1971
                        "\\b\\w+\\s+\\d{1,2},?\\s+\\d{4}\\b|" +      // December 2, 1971
                        "\\b\\d{4}\\b"                                // 1971
        );
        Set<String> dates1 = extractMatches(s1, datePattern);
        Set<String> dates2 = extractMatches(s2, datePattern);

        // Extract numbers (including decimals)
        Pattern numberPattern = Pattern.compile("\\b\\d+(?:\\.\\d+)?\\b");
        Set<String> numbers1 = extractMatches(s1, numberPattern);
        Set<String> numbers2 = extractMatches(s2, numberPattern);

        // Compare entities - if both sets are empty, perfect match
        double dateMatch = compareSets(dates1, dates2);
        double numberMatch = compareSets(numbers1, numbers2);

        // Average the scores
        return (dateMatch + numberMatch) / 2.0;
    }

    /**
     * Extract all matches of a pattern from text
     */
    private Set<String> extractMatches(String text, Pattern pattern) {
        Set<String> matches = new HashSet<>();
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            matches.add(matcher.group().toLowerCase().replaceAll("[,\\s]", ""));
        }
        return matches;
    }

    /**
     * Compare two sets and return similarity score
     */
    private double compareSets(Set<String> set1, Set<String> set2) {
        if (set1.isEmpty() && set2.isEmpty()) return 1.0;
        if (set1.isEmpty() || set2.isEmpty()) return 0.0;

        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        // Use the maximum size to avoid penalizing when one set has more entities
        int maxSize = Math.max(set1.size(), set2.size());
        return (double) intersection.size() / maxSize;
    }

    /**
     * Levenshtein Distance Similarity (normalized)
     * Measures character-level edit distance
     */
    public double calculateLevenshteinSimilarity(String s1, String s2) {
        int distance = levenshteinDistance(s1, s2);
        int maxLen = Math.max(s1.length(), s2.length());
        return maxLen == 0 ? 1.0 : 1.0 - ((double) distance / maxLen);
    }

    private int levenshteinDistance(String s1, String s2) {
        int[][] dp = new int[s1.length() + 1][s2.length() + 1];

        for (int i = 0; i <= s1.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= s2.length(); j++) dp[0][j] = j;

        for (int i = 1; i <= s1.length(); i++) {
            for (int j = 1; j <= s2.length(); j++) {
                int cost = s1.charAt(i - 1) == s2.charAt(j - 1) ? 0 : 1;
                dp[i][j] = Math.min(Math.min(
                                dp[i - 1][j] + 1,      // deletion
                                dp[i][j - 1] + 1),     // insertion
                        dp[i - 1][j - 1] + cost // substitution
                );
            }
        }
        return dp[s1.length()][s2.length()];
    }

    /**
     * Jaro-Winkler Similarity
     * Better for shorter strings and typos
     */
    public double calculateJaroWinklerSimilarity(String s1, String s2) {
        if (s1.equals(s2)) return 1.0;

        int len1 = s1.length();
        int len2 = s2.length();

        if (len1 == 0 && len2 == 0) return 1.0;
        if (len1 == 0 || len2 == 0) return 0.0;

        int matchDistance = Math.max(len1, len2) / 2 - 1;
        boolean[] s1Matches = new boolean[len1];
        boolean[] s2Matches = new boolean[len2];

        int matches = 0;
        int transpositions = 0;

        for (int i = 0; i < len1; i++) {
            int start = Math.max(0, i - matchDistance);
            int end = Math.min(i + matchDistance + 1, len2);

            for (int j = start; j < end; j++) {
                if (s2Matches[j] || s1.charAt(i) != s2.charAt(j)) continue;
                s1Matches[i] = true;
                s2Matches[j] = true;
                matches++;
                break;
            }
        }

        if (matches == 0) return 0.0;

        int k = 0;
        for (int i = 0; i < len1; i++) {
            if (!s1Matches[i]) continue;
            while (!s2Matches[k]) k++;
            if (s1.charAt(i) != s2.charAt(k)) transpositions++;
            k++;
        }

        double jaro = ((double) matches / len1 +
                (double) matches / len2 +
                (double) (matches - transpositions / 2.0) / matches) / 3.0;

        // Jaro-Winkler modification
        int prefix = 0;
        for (int i = 0; i < Math.min(4, Math.min(len1, len2)); i++) {
            if (s1.charAt(i) == s2.charAt(i)) prefix++;
            else break;
        }

        return jaro + prefix * 0.1 * (1.0 - jaro);
    }

    /**
     * Cosine Similarity using TF (Term Frequency)
     * Measures word-level similarity
     */
    public double calculateCosineSimilarity(String s1, String s2) {
        List<String> words1 = tokenize(s1);
        List<String> words2 = tokenize(s2);

        if (words1.isEmpty() && words2.isEmpty()) return 1.0;
        if (words1.isEmpty() || words2.isEmpty()) return 0.0;

        Map<String, Integer> freq1 = getFrequencyMap(words1);
        Map<String, Integer> freq2 = getFrequencyMap(words2);

        Set<String> allWords = new HashSet<>();
        allWords.addAll(freq1.keySet());
        allWords.addAll(freq2.keySet());

        double dotProduct = 0.0;
        double norm1 = 0.0;
        double norm2 = 0.0;

        for (String word : allWords) {
            int f1 = freq1.getOrDefault(word, 0);
            int f2 = freq2.getOrDefault(word, 0);
            dotProduct += f1 * f2;
            norm1 += f1 * f1;
            norm2 += f2 * f2;
        }

        if (norm1 == 0.0 || norm2 == 0.0) return 0.0;
        return dotProduct / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }

    /**
     * Semantic Similarity (improved keyword-based approach with stemming-like logic)
     */
    public double calculateSemanticSimilarity(String s1, String s2) {
        Set<String> words1 = new HashSet<>(tokenize(s1));
        Set<String> words2 = new HashSet<>(tokenize(s2));

        if (words1.isEmpty() && words2.isEmpty()) return 1.0;
        if (words1.isEmpty() || words2.isEmpty()) return 0.0;

        Set<String> intersection = new HashSet<>(words1);
        intersection.retainAll(words2);

        Set<String> union = new HashSet<>(words1);
        union.addAll(words2);

        // Jaccard similarity
        double jaccard = (double) intersection.size() / union.size();

        // Overlap coefficient (more forgiving for length differences)
        double overlap = (double) intersection.size() /
                Math.min(words1.size(), words2.size());

        // Combined score with higher weight on overlap
        return (jaccard * 0.4) + (overlap * 0.6);
    }

    private List<String> tokenize(String text) {
        return Arrays.stream(text.split("\\s+"))
                .filter(w -> !w.isEmpty())
                .map(String::toLowerCase)
                .collect(Collectors.toList());
    }

    private Map<String, Integer> getFrequencyMap(List<String> words) {
        Map<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        return freq;
    }

    /**
     * Generate detailed report
     */
    public String generateReport(Map<String, ValidationResult> results) {
        StringBuilder report = new StringBuilder();
        report.append("=== CHATBOT VALIDATION REPORT ===\n\n");

        int total = results.size();
        int passed = (int) results.values().stream().filter(ValidationResult::isPassed).count();

        report.append(String.format("Total Tests: %d\n", total));
        report.append(String.format("Passed: %d (%.1f%%)\n", passed, (double) passed / total * 100));
        report.append(String.format("Failed: %d (%.1f%%)\n\n", total - passed,
                (double) (total - passed) / total * 100));

        for (Map.Entry<String, ValidationResult> entry : results.entrySet()) {
            report.append(String.format("Test: %s\n", entry.getKey()));
            report.append(entry.getValue().getFeedback());
            report.append("\n");
        }

        return report.toString();
    }
}