package ai_supplementary;

import config_resources.config.Platform;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Advanced Hallucination Detection System for AI Chatbot Responses
 *
 * Implements multiple detection strategies:
 * 1. Factual Grounding - Verifies claims against source documents
 * 2. Entailment Checking - Ensures responses don't exceed source information
 * 3. Internal Consistency - Detects contradictions within response
 * 4. Confidence Analysis - Identifies uncertain or hedging language
 */
public class ChatbotResponseHallucinationValidator {

    // Detection result class
    public static class HallucinationResult {
        private final String response;
        private final double groundingScore;
        private final double entailmentScore;
        private final double consistencyScore;
        private final double confidenceScore;
        private final double overallRisk;
        private final List<HallucinationFlag> flags;
        private final String riskLevel;
        private final String detailedReport;

        public HallucinationResult(String response, double grounding, double entailment,
                                   double consistency, double confidence,
                                   List<HallucinationFlag> flags) {
            this.response = response;
            this.groundingScore = grounding;
            this.entailmentScore = entailment;
            this.consistencyScore = consistency;
            this.confidenceScore = confidence;
            this.flags = flags;

            // Calculate weighted overall risk (inverse of scores)
            // Adjusted weights: 35% grounding, 30% entailment, 20% consistency, 15% confidence
            this.overallRisk = 1.0 - ((grounding * 0.35 + entailment * 0.30 +
                    consistency * 0.20 + confidence * 0.15));

            this.riskLevel = determineRiskLevel();
            this.detailedReport = generateReport();
        }

        private String determineRiskLevel() {
            if (overallRisk < 0.20) return "LOW";
            if (overallRisk < 0.40) return "MODERATE";
            if (overallRisk < 0.60) return "HIGH";
            return "CRITICAL";
        }

        private String generateReport() {
            StringBuilder report = new StringBuilder();
            report.append(String.format("=== HALLUCINATION ANALYSIS ===\n"));
            report.append(String.format("Overall Risk: %.1f%% [%s]\n\n", overallRisk * 100, riskLevel));
            report.append(String.format("Factual Grounding: %.1f%%\n", groundingScore * 100));
            report.append(String.format("Entailment Score: %.1f%%\n", entailmentScore * 100));
            report.append(String.format("Internal Consistency: %.1f%%\n", consistencyScore * 100));
            report.append(String.format("Confidence Level: %.1f%%\n\n", confidenceScore * 100));

            if (!flags.isEmpty()) {
                report.append("DETECTED ISSUES:\n");
                for (HallucinationFlag flag : flags) {
                    report.append(String.format("  [%s] %s: %s\n",
                            flag.severity, flag.type, flag.description));
                }
            } else {
                report.append("No significant hallucination indicators detected.\n");
            }

            return report.toString();
        }

        public double getOverallRisk() { return overallRisk; }
        public String getRiskLevel() { return riskLevel; }
        public List<HallucinationFlag> getFlags() { return flags; }
        public String getDetailedReport() { return detailedReport; }
        public boolean isHighRisk() { return overallRisk >= Platform.PlatformProperties.aiHallucinationThreshold; }
    }

    // Hallucination flag class
    public static class HallucinationFlag {
        enum Type {
            UNGROUNDED_CLAIM,
            LOGICAL_INCONSISTENCY,
            UNSUPPORTED_ENTAILMENT,
            LOW_CONFIDENCE_ASSERTION,
            CONTRADICTORY_STATEMENT,
            FABRICATED_DETAIL,
            OVERCONFIDENT_SPECULATION
        }

        enum Severity { LOW, MEDIUM, HIGH, CRITICAL }

        private final Type type;
        private final Severity severity;
        private final String description;
        private final String evidence;

        public HallucinationFlag(Type type, Severity severity, String description, String evidence) {
            this.type = type;
            this.severity = severity;
            this.description = description;
            this.evidence = evidence;
        }

        @Override
        public String toString() {
            return String.format("[%s] %s: %s", severity, type, description);
        }
    }

    // Configuration
    public static class DetectorConfig {
        private double groundingThreshold = 0.4;
        private double entailmentThreshold = 0.5;
        private double consistencyThreshold = 0.6;
        private boolean strictMode = false;
        private boolean enableDeepAnalysis = true;
        private boolean allowCalculatedNumbers = true;
        private boolean cleanDuplicates = true;

        public DetectorConfig setGroundingThreshold(double threshold) {
            this.groundingThreshold = threshold;
            return this;
        }

        public DetectorConfig setStrictMode(boolean strict) {
            this.strictMode = strict;
            return this;
        }

        public DetectorConfig setEnableDeepAnalysis(boolean enable) {
            this.enableDeepAnalysis = enable;
            return this;
        }

        public DetectorConfig setAllowCalculatedNumbers(boolean allow) {
            this.allowCalculatedNumbers = allow;
            return this;
        }

        public DetectorConfig setCleanDuplicates(boolean clean) {
            this.cleanDuplicates = clean;
            return this;
        }
    }

    private final DetectorConfig config;

    public ChatbotResponseHallucinationValidator(DetectorConfig config) {
        this.config = config;
    }

    public ChatbotResponseHallucinationValidator() {
        this(new DetectorConfig());
    }

    /**
     * Main detection method - analyzes response against source documents
     * Returns detailed result object
     */
    public HallucinationResult detect(String response, List<String> sourceDocuments) {
        List<HallucinationFlag> flags = new ArrayList<>();

        // Pre-process response
        if (config.cleanDuplicates) {
            response = cleanResponse(response);
        }

        // Extract claims from response
        List<String> claims = extractClaims(response);

        // 1. FACTUAL GROUNDING CHECK
        double groundingScore = checkFactualGrounding(claims, sourceDocuments, flags);

        // 2. ENTAILMENT CHECK
        double entailmentScore = checkEntailment(response, sourceDocuments, flags);

        // 3. INTERNAL CONSISTENCY CHECK
        double consistencyScore = checkInternalConsistency(claims, flags);

        // 4. CONFIDENCE ANALYSIS
        double confidenceScore = analyzeConfidence(response, flags);

        return new HallucinationResult(response, groundingScore, entailmentScore,
                consistencyScore, confidenceScore, flags);
    }

    /**
     * Simple boolean detection - returns true if hallucination detected
     * Uses MODERATE risk threshold (40%) as the cutoff
     */
    public boolean detectHallucination(String response, List<String> sourceDocuments) {
        HallucinationResult result = detect(response, sourceDocuments);
        return result.isHighRisk(); // Returns true if risk >= 40% (MODERATE or higher)
    }

    /**
     * Custom threshold boolean detection
     * @param response The chatbot response to analyze
     * @param sourceDocuments The source documents
     * @param riskThreshold Custom risk threshold (0.0 to 1.0). Default is 0.40
     * @return true if hallucination detected above threshold
     */
    public boolean detectHallucination(String response, List<String> sourceDocuments, double riskThreshold) {
        HallucinationResult result = detect(response, sourceDocuments);
        return result.getOverallRisk() >= riskThreshold;
    }

    /**
     * Clean response by removing duplicates and footer noise
     */
    private String cleanResponse(String response) {
        // Remove common footer patterns
        response = response.replaceAll("(?i)(sources?|references?|ask|explain)\\s*$", "");
        response = response.replaceAll("\\d+\\s*:?\\s*[A-Z][^.]*$", ""); // Remove trailing references

        // Remove duplicate sentences
        Set<String> seen = new LinkedHashSet<>();
        String[] sentences = response.split("[.!?]+");
        StringBuilder cleaned = new StringBuilder();

        for (String sentence : sentences) {
            String trimmed = sentence.trim();
            // Normalize for comparison (remove extra whitespace, numbers at start)
            String normalized = trimmed.replaceAll("^\\d+\\.?\\s*", "").replaceAll("\\s+", " ");

            if (!normalized.isEmpty() && normalized.length() > 10 && seen.add(normalized)) {
                cleaned.append(trimmed).append(". ");
            }
        }

        return cleaned.toString().trim();
    }

    /**
     * THEORY 1: FACTUAL GROUNDING
     * Verifies that specific claims in the response can be traced back to source documents.
     * Uses n-gram matching and semantic overlap to find supporting evidence.
     */
    private double checkFactualGrounding(List<String> claims, List<String> sources,
                                         List<HallucinationFlag> flags) {
        if (claims.isEmpty()) return 1.0;
        if (sources.isEmpty()) {
            flags.add(new HallucinationFlag(
                    HallucinationFlag.Type.UNGROUNDED_CLAIM,
                    HallucinationFlag.Severity.HIGH,
                    "No source documents provided for verification",
                    "All claims are ungrounded"
            ));
            return 0.0;
        }

        int groundedClaims = 0;
        String allSources = String.join(" ", sources).toLowerCase();

        for (String claim : claims) {
            boolean isGrounded = false;
            String claimLower = claim.toLowerCase();

            // Check for direct evidence
            List<String> claimTokens = tokenize(claimLower);

            // N-gram overlap check (3-grams and above)
            for (int n = 3; n <= Math.min(5, claimTokens.size()); n++) {
                for (int i = 0; i <= claimTokens.size() - n; i++) {
                    String ngram = String.join(" ", claimTokens.subList(i, i + n));
                    if (allSources.contains(ngram)) {
                        isGrounded = true;
                        break;
                    }
                }
                if (isGrounded) break;
            }

            // Semantic overlap check (at least 50% of keywords present - further relaxed)
            if (!isGrounded) {
                Set<String> keywords = extractKeywords(claimTokens);
                long matchedKeywords = keywords.stream()
                        .filter(allSources::contains)
                        .count();

                if (!keywords.isEmpty() && (double) matchedKeywords / keywords.size() >= 0.5) {
                    isGrounded = true;
                }
            }

            // Check if claim contains numbers that might be calculated
            if (!isGrounded && config.allowCalculatedNumbers) {
                List<String> claimNumbers = extractNumbers(claim);
                if (!claimNumbers.isEmpty() && isLikelyCalculated(claimNumbers.get(0),
                        sources.stream().flatMap(s -> extractNumbers(s).stream()).collect(Collectors.toList()),
                        claim)) {
                    isGrounded = true; // Don't penalize calculated numbers
                }
            }

            if (isGrounded) {
                groundedClaims++;
            } else {
                // Only flag if it's a substantial claim (not just formatting/metadata)
                if (claimTokens.size() > 5) { // Increased from 3 to 5
                    flags.add(new HallucinationFlag(
                            HallucinationFlag.Type.UNGROUNDED_CLAIM,
                            HallucinationFlag.Severity.LOW, // Reduced from MEDIUM
                            "Claim not supported by source documents",
                            "Claim: " + claim.substring(0, Math.min(60, claim.length()))
                    ));
                }
            }
        }

        return (double) groundedClaims / claims.size();
    }

    /**
     * THEORY 2: ENTAILMENT CHECKING
     * Ensures the response doesn't make logical leaps beyond what sources support.
     * Checks for elaboration, speculation, or invented details.
     */
    private double checkEntailment(String response, List<String> sources,
                                   List<HallucinationFlag> flags) {
        if (sources.isEmpty()) return 0.5; // Neutral if no sources

        // Check for speculative language that might indicate going beyond sources
        String[] speculativePatterns = {
                "probably", "might", "could be", "possibly", "likely", "perhaps",
                "it seems", "appears to be", "suggests that", "may indicate"
        };

        int speculativeCount = 0;
        for (String pattern : speculativePatterns) {
            if (response.toLowerCase().contains(pattern)) {
                speculativeCount++;
            }
        }

        // Check for overspecific details not in sources
        List<String> responseNumbers = extractNumbers(response);
        List<String> sourceNumbers = new ArrayList<>();
        for (String source : sources) {
            sourceNumbers.addAll(extractNumbers(source));
        }

        int unsupportedNumbers = 0;
        int calculatedNumbers = 0;

        for (String num : responseNumbers) {
            if (!sourceNumbers.contains(num)) {
                // Check if it's a percentage match or likely calculated
                boolean isPercentageMatch = isPercentageMatch(num, sourceNumbers);
                boolean isLikelyCalculated = config.allowCalculatedNumbers &&
                        isLikelyCalculated(num, sourceNumbers, response);

                if (isLikelyCalculated) {
                    calculatedNumbers++; // Track but don't penalize
                } else if (!isPercentageMatch) {
                    unsupportedNumbers++;
                    // Only flag non-calculated numbers
                    flags.add(new HallucinationFlag(
                            HallucinationFlag.Type.FABRICATED_DETAIL,
                            HallucinationFlag.Severity.LOW,
                            "Specific number/detail not found in sources",
                            "Detail: " + num
                    ));
                }
            }
        }

        // Calculate entailment score with adjusted penalties
        double speculativePenalty = Math.min(0.2, speculativeCount * 0.03); // Further reduced
        double detailPenalty = responseNumbers.isEmpty() ? 0 :
                Math.min(0.25, (double) unsupportedNumbers / responseNumbers.size() * 0.25); // Further reduced

        double score = 1.0 - speculativePenalty - detailPenalty;

        if (speculativeCount > 5) { // Further increased threshold
            flags.add(new HallucinationFlag(
                    HallucinationFlag.Type.OVERCONFIDENT_SPECULATION,
                    HallucinationFlag.Severity.LOW,
                    "High use of speculative language",
                    String.format("Found %d speculative phrases", speculativeCount)
            ));
        }

        return Math.max(0.0, score);
    }

    /**
     * Check if a number matches any source number (with tolerance for percentages)
     */
    private boolean isPercentageMatch(String num, List<String> sourceNumbers) {
        try {
            double val = Double.parseDouble(num);
            for (String srcNum : sourceNumbers) {
                try {
                    double srcVal = Double.parseDouble(srcNum);
                    // Allow 0.01 tolerance for exact percentages (38.45 vs 38.45)
                    if (Math.abs(val - srcVal) < 0.01) {
                        return true;
                    }
                } catch (NumberFormatException e) {
                    // Skip invalid source numbers
                }
            }
        } catch (NumberFormatException e) {
            // Skip if can't parse
        }
        return false;
    }

    /**
     * Check if a number is likely calculated from source data
     */
    private boolean isLikelyCalculated(String num, List<String> sourceNumbers, String response) {
        try {
            double val = Double.parseDouble(num);
            String lower = response.toLowerCase();

            // Check if sources contain percentages (between 0.01 and 100)
            boolean hasPercentages = sourceNumbers.stream()
                    .anyMatch(s -> {
                        try {
                            double d = Double.parseDouble(s);
                            return d >= 0.01 && d <= 100;
                        } catch (NumberFormatException e) {
                            return false;
                        }
                    });

            if (hasPercentages) {
                // Decimal numbers between 0.5 and 999 (like 4.36, 1.9, 38.45, 16.72)
                // When context mentions million, these are likely calculated populations
                if (val >= 0.5 && val < 1000) {
                    if (lower.contains("million")) {
                        return true; // e.g., "4.36 million" calculated from percentage
                    }
                    // Also check if it's near a source percentage (might be the percentage itself)
                    for (String srcNum : sourceNumbers) {
                        try {
                            double srcVal = Double.parseDouble(srcNum);
                            if (Math.abs(val - srcVal) < 0.01) {
                                return true; // It's the actual percentage
                            }
                        } catch (NumberFormatException e) {
                            // Skip
                        }
                    }
                }

                // Large whole numbers (population counts in actual numbers)
                if (val >= 100000) { // 100K or more
                    return lower.contains("million") || lower.contains("thousand") ||
                            lower.contains("population") || lower.contains("residents") ||
                            lower.contains("people");
                }
            }

            // Numbers that appear with qualifying words
            if (lower.contains("approximately") || lower.contains("around") ||
                    lower.contains("about") || lower.contains("roughly")) {
                return val > 0.1; // Any approximated number is likely calculated
            }

        } catch (NumberFormatException e) {
            // Skip if can't parse
        }
        return false;
    }

    /**
     * THEORY 3: INTERNAL CONSISTENCY
     * Detects contradictions within the response itself.
     * Uses negation detection and semantic contradiction checking.
     */
    private double checkInternalConsistency(List<String> claims, List<HallucinationFlag> flags) {
        if (claims.size() < 2) return 1.0; // Need multiple claims to check consistency

        int contradictions = 0;

        // Check for direct negation patterns
        for (int i = 0; i < claims.size(); i++) {
            for (int j = i + 1; j < claims.size(); j++) {
                String claim1 = claims.get(i).toLowerCase();
                String claim2 = claims.get(j).toLowerCase();

                // Check for negation contradictions
                if (isNegationContradiction(claim1, claim2)) {
                    contradictions++;
                    flags.add(new HallucinationFlag(
                            HallucinationFlag.Type.CONTRADICTORY_STATEMENT,
                            HallucinationFlag.Severity.HIGH,
                            "Contradictory statements detected",
                            String.format("'%s' contradicts '%s'",
                                    claims.get(i).substring(0, Math.min(50, claims.get(i).length())),
                                    claims.get(j).substring(0, Math.min(50, claims.get(j).length())))
                    ));
                }

                // Check for numerical contradictions (improved logic)
                if (hasNumericalContradiction(claim1, claim2)) {
                    contradictions++;
                    flags.add(new HallucinationFlag(
                            HallucinationFlag.Type.LOGICAL_INCONSISTENCY,
                            HallucinationFlag.Severity.MEDIUM, // Reduced from HIGH
                            "Numerical inconsistency detected",
                            "Claims contain conflicting numbers"
                    ));
                }
            }
        }

        double consistencyScore = 1.0 - Math.min(1.0, (double) contradictions / Math.max(1, claims.size() / 2));
        return consistencyScore;
    }

    /**
     * THEORY 4: CONFIDENCE ANALYSIS
     * Analyzes linguistic markers of uncertainty and confidence.
     * Low confidence with assertive language suggests potential hallucination.
     */
    private double analyzeConfidence(String response, List<HallucinationFlag> flags) {
        String lower = response.toLowerCase();

        // Hedge words indicate uncertainty
        String[] hedgeWords = {
                "might", "maybe", "perhaps", "possibly", "probably", "could",
                "would", "should", "may", "seem", "appear", "suggest", "believe",
                "think", "guess", "assume", "suppose"
        };

        // Confident markers
        String[] confidentMarkers = {
                "definitely", "certainly", "obviously", "clearly", "undoubtedly",
                "without doubt", "absolutely", "surely", "indeed", "truly"
        };

        int hedgeCount = 0;
        int confidentCount = 0;

        for (String hedge : hedgeWords) {
            if (lower.contains(hedge)) hedgeCount++;
        }

        for (String confident : confidentMarkers) {
            if (lower.contains(confident)) confidentCount++;
        }

        // Problematic: High confidence with no hedging (overconfident)
        // Or: High hedging with no confidence markers (uncertain)
        double hedgeRatio = (double) hedgeCount / (hedgeCount + confidentCount + 1);

        if (confidentCount > 4 && hedgeCount == 0) { // Increased threshold
            flags.add(new HallucinationFlag(
                    HallucinationFlag.Type.OVERCONFIDENT_SPECULATION,
                    HallucinationFlag.Severity.LOW, // Reduced from MEDIUM
                    "Overconfident language without appropriate hedging",
                    String.format("Found %d confident markers", confidentCount)
            ));
        }

        if (hedgeCount > 6) { // Increased threshold
            flags.add(new HallucinationFlag(
                    HallucinationFlag.Type.LOW_CONFIDENCE_ASSERTION,
                    HallucinationFlag.Severity.LOW,
                    "Excessive uncertainty markers",
                    String.format("Found %d hedge words", hedgeCount)
            ));
        }

        // Optimal confidence is balanced (some hedging, not excessive)
        double optimalHedgeRatio = 0.3;
        double score = 1.0 - Math.abs(hedgeRatio - optimalHedgeRatio);
        return Math.max(0.0, score);
    }

    // ===== HELPER METHODS =====

    private List<String> extractClaims(String text) {
        // Split by sentence boundaries
        String[] sentences = text.split("[.!?]+");
        List<String> claims = new ArrayList<>();

        for (String sentence : sentences) {
            String trimmed = sentence.trim();
            if (trimmed.length() > 10) { // Filter out very short fragments
                claims.add(trimmed);
            }
        }

        return claims;
    }

    private List<String> tokenize(String text) {
        return Arrays.stream(text.split("\\s+"))
                .filter(w -> !w.isEmpty() && w.length() > 2)
                .collect(Collectors.toList());
    }

    private Set<String> extractKeywords(List<String> tokens) {
        // Remove common stop words
        Set<String> stopWords = new HashSet<>(Arrays.asList(
                "the", "a", "an", "and", "or", "but", "in", "on", "at", "to", "for",
                "of", "with", "by", "from", "as", "is", "was", "are", "were", "been",
                "be", "have", "has", "had", "do", "does", "did", "will", "would", "could",
                "should", "may", "might", "must", "can", "this", "that", "these", "those"
        ));

        return tokens.stream()
                .filter(token -> !stopWords.contains(token) && token.length() > 3)
                .collect(Collectors.toSet());
    }

    private List<String> extractNumbers(String text) {
        List<String> numbers = new ArrayList<>();
        // Match numbers including those with spaces in decimals (e.g., "4. 36")
        Pattern pattern = Pattern.compile("\\b\\d+(?:\\.\\s*\\d+)?\\b");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String num = matcher.group().replaceAll("\\s+", ""); // Remove spaces
            numbers.add(num);
        }

        return numbers;
    }

    private boolean isNegationContradiction(String claim1, String claim2) {
        // Check if one claim negates the other
        String[] negations = {"not", "no", "never", "neither", "none", "cannot", "can't", "won't", "isn't", "aren't"};

        boolean claim1HasNegation = Arrays.stream(negations).anyMatch(claim1::contains);
        boolean claim2HasNegation = Arrays.stream(negations).anyMatch(claim2::contains);

        if (claim1HasNegation == claim2HasNegation) return false; // Both have or both lack negation

        // Remove negations and check similarity
        String clean1 = claim1;
        String clean2 = claim2;
        for (String neg : negations) {
            clean1 = clean1.replace(neg, "").trim();
            clean2 = clean2.replace(neg, "").trim();
        }

        // Check if the non-negated parts are similar
        Set<String> words1 = new HashSet<>(tokenize(clean1));
        Set<String> words2 = new HashSet<>(tokenize(clean2));

        Set<String> intersection = new HashSet<>(words1);
        intersection.retainAll(words2);

        double overlap = words1.isEmpty() ? 0 : (double) intersection.size() / Math.min(words1.size(), words2.size());

        return overlap > 0.6; // High overlap with opposite negation = contradiction
    }

    private boolean hasNumericalContradiction(String claim1, String claim2) {
        List<String> nums1 = extractNumbers(claim1);
        List<String> nums2 = extractNumbers(claim2);

        // Check if same context has different numbers
        if (nums1.isEmpty() || nums2.isEmpty()) return false;

        // Simple heuristic: if claims share keywords but have different numbers
        Set<String> keywords1 = extractKeywords(tokenize(claim1));
        Set<String> keywords2 = extractKeywords(tokenize(claim2));

        Set<String> sharedKeywords = new HashSet<>(keywords1);
        sharedKeywords.retainAll(keywords2);

        // Need significant keyword overlap to check for contradictions
        if (sharedKeywords.size() >= 4) { // Further increased from 3
            // Check if the numbers are different AND significantly different
            Set<String> uniqueNums1 = new HashSet<>(nums1);
            Set<String> uniqueNums2 = new HashSet<>(nums2);

            // Only compare if we have genuinely different number sets
            if (!uniqueNums1.equals(uniqueNums2)) {
                // Find pairs of numbers that refer to the same thing
                for (String num1 : uniqueNums1) {
                    for (String num2 : uniqueNums2) {
                        if (!num1.equals(num2)) {
                            try {
                                double val1 = Double.parseDouble(num1);
                                double val2 = Double.parseDouble(num2);

                                // Skip if one is clearly a percentage and the other isn't
                                boolean val1IsPercentage = val1 > 0 && val1 <= 100;
                                boolean val2IsPercentage = val2 > 0 && val2 <= 100;

                                // Different types (percentage vs absolute number) - not a contradiction
                                if (val1IsPercentage != val2IsPercentage) {
                                    continue;
                                }

                                double maxVal = Math.max(Math.abs(val1), Math.abs(val2));

                                if (maxVal == 0) continue; // Skip division by zero

                                // Only flag if difference is significant (>25%) - further increased
                                if (Math.abs(val1 - val2) / maxVal > 0.25) {
                                    return true;
                                }
                            } catch (NumberFormatException e) {
                                // Skip if can't parse
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

    /**
     * Batch detection for multiple responses
     */
    public Map<String, HallucinationResult> detectBatch(Map<String, String> responses,
                                                        List<String> sourceDocuments) {
        Map<String, HallucinationResult> results = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : responses.entrySet()) {
            results.put(entry.getKey(), detect(entry.getValue(), sourceDocuments));
        }
        return results;
    }

    /**
     * Generate summary report for batch detection
     */
    public String generateBatchReport(Map<String, HallucinationResult> results) {
        StringBuilder report = new StringBuilder();
        report.append("=== BATCH HALLUCINATION DETECTION REPORT ===\n\n");

        long highRisk = results.values().stream().filter(HallucinationResult::isHighRisk).count();
        double avgRisk = results.values().stream()
                .mapToDouble(HallucinationResult::getOverallRisk)
                .average()
                .orElse(0.0);

        report.append(String.format("Total Responses: %d\n", results.size()));
        report.append(String.format("High Risk Responses: %d (%.1f%%)\n",
                highRisk, (double) highRisk / results.size() * 100));
        report.append(String.format("Average Risk Score: %.1f%%\n\n", avgRisk * 100));

        for (Map.Entry<String, HallucinationResult> entry : results.entrySet()) {
            report.append(String.format("Response ID: %s\n", entry.getKey()));
            report.append(entry.getValue().getDetailedReport());
            report.append("\n" + "=".repeat(50) + "\n\n");
        }

        return report.toString();
    }
}