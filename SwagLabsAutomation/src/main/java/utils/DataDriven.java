package utils;

import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileInputStream;
import java.io.InputStream;




public class DataDriven {
    public static JSONObject jsonReader() {
        try {
            InputStream is = DataDriven.class.getClassLoader().getResourceAsStream("testData.json");

            if (is == null) {
                throw new RuntimeException("testData.json not found in resources");
            }

            JSONTokener tokener = new JSONTokener(is);
            return new JSONObject(tokener);

        } catch (Exception e) {
            throw new RuntimeException("Error reading JSON file", e);
        }
    }
}