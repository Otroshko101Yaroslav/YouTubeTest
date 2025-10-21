package utils;

import java.util.Random;

public class TestData {
    private static final Random random = new Random();

    public static String generateRandomSearchQuery() {
        int digitCount = random.nextInt(3) + 2;
        StringBuilder query = new StringBuilder();
        
        for (int i = 0; i < digitCount; i++) {
            query.append(random.nextInt(10));
        }
        
        return query.toString();
    }
}
