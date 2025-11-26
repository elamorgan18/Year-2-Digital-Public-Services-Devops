package uk.ac.cf.spring.ase_25_team_2.results;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ResultsService {

    public Map<String, Integer> getCategoryScores() {
        // This is a placeholder for the actual logic to calculate scores.
        Map<String, Integer> categoryScores = new HashMap<>();
        categoryScores.put("Category 1", 80);
        categoryScores.put("Category 2", 65);
        categoryScores.put("Category 3", 90);
        return categoryScores;
    }
}

