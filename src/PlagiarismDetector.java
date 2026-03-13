import java.util.*;

class PlagiarismDetector {

    private Map<String, Set<String>> ngramIndex = new HashMap<>();
    private int N = 5;

    public void indexDocument(String docId, String text) {

        String[] words = text.split(" ");

        for (int i = 0; i <= words.length - N; i++) {

            StringBuilder gram = new StringBuilder();

            for (int j = 0; j < N; j++)
                gram.append(words[i + j]).append(" ");

            String ngram = gram.toString();

            ngramIndex
                    .computeIfAbsent(ngram, k -> new HashSet<>())
                    .add(docId);
        }
    }

    public Map<String, Integer> findMatches(String text) {

        Map<String, Integer> similarity = new HashMap<>();

        String[] words = text.split(" ");

        for (int i = 0; i <= words.length - N; i++) {

            String gram = "";

            for (int j = 0; j < N; j++)
                gram += words[i + j] + " ";

            if (ngramIndex.containsKey(gram)) {

                for (String doc : ngramIndex.get(gram)) {

                    similarity.put(doc,
                            similarity.getOrDefault(doc, 0) + 1);
                }
            }
        }

        return similarity;
    }
}