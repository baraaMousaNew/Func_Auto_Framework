package ai_supplementary;

import org.apache.commons.text.similarity.*;
import org.apache.lucene.analysis.TokenStream;
import org.apache.lucene.analysis.ar.ArabicAnalyzer;
import org.apache.lucene.analysis.tokenattributes.CharTermAttribute;


import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class ChatbotResponseSimilarityValidatorApache {

    public double calculateENSimilarity(String expected, String actual) {
        CosineSimilarity cosineSimilarity = new CosineSimilarity();
        Map<CharSequence, Integer> expectedVector = createTermFrequencyVector(expected);
        Map<CharSequence, Integer> actualVector = createTermFrequencyVector(actual);
        return cosineSimilarity.cosineSimilarity(expectedVector, actualVector);
    }

    private Map<CharSequence, Integer> createTermFrequencyVector(String text) {
        // Preprocessing: convert to lowercase and split into words
        String[] words = text.toLowerCase()
                .replaceAll("[^a-zA-Z\\s]", "") // Remove punctuation
                .split("\\s+");

        // Count term frequencies
        return Arrays.stream(words)
                .collect(Collectors.groupingBy(
                        word -> word,
                        Collectors.summingInt(word -> 1)
                ));
    }

    public double calculateARSimilarity(String text1, String text2) {
        List<String> tokens1 = tokenizeArabicText(text1);
        List<String> tokens2 = tokenizeArabicText(text2);

        Set<String> uniqueTokens1 = new HashSet<>(tokens1);
        Set<String> uniqueTokens2 = new HashSet<>(tokens2);

        Set<String> intersection = new HashSet<>(uniqueTokens1);
        intersection.retainAll(uniqueTokens2);

        Set<String> union = new HashSet<>(uniqueTokens1);
        union.addAll(uniqueTokens2);

        return (double) intersection.size() / union.size();
    }

    public List<String> tokenizeArabicText(String text) {
        List<String> tokens = new ArrayList<>();

        try (ArabicAnalyzer analyzer = new ArabicAnalyzer()) {
            TokenStream tokenStream = analyzer.tokenStream("content", text);
            tokenStream.reset();

            CharTermAttribute charTermAttribute = tokenStream.getAttribute(CharTermAttribute.class);

            while (tokenStream.incrementToken()) {
                tokens.add(charTermAttribute.toString());
            }

            tokenStream.end();
        }catch (Exception e){
            new RuntimeException("Error while analyzing arabic");
        }

        return tokens;
    }

}
