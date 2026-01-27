package demineur;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScoreManager {
    private static final String FILE_PATH = "scores.json";
    public static void saveScore(int w, int h, int m, String pseudo, long time) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        File file = new File(FILE_PATH);
        Map<String, List<ScoreEntry>> allScores;
        String categoryName = String.format("%dx%d (%d mines)", w, h, m);

        try {
            if (file.exists()) {
                allScores = mapper.readValue(file, new TypeReference<Map<String, List<ScoreEntry>>>() {});
            } else {
                allScores = new HashMap<>();
            }
            List<ScoreEntry> categoryScores = allScores.getOrDefault(categoryName, new ArrayList<>());
            categoryScores.add(new ScoreEntry(pseudo, time));
            allScores.put(categoryName, categoryScores);
            mapper.writeValue(file, allScores);
            System.out.println("Score enregistré dans " + FILE_PATH);

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Erreur lors de la sauvegarde du score.");
        }
    }
}