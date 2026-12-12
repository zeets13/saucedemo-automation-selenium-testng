package utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {

    public static Object[][] getLoginData() throws IOException {

        InputStream input = CSVReader.class
                .getResourceAsStream("/testdata/login.csv");

        if (input == null) {
            throw new IOException("Could not find login.csv");
        }

        List<Object[]> data = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(input, StandardCharsets.UTF_8))) {

            // Skip the CSV header
            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] values = line.split(",", -1);

                data.add(new Object[]{
                        values[0],
                        values[1],
                        values[2]
                });
            }
        }

        return data.toArray(new Object[0][]);
    }
}
