package utils;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
 
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.InputStream;

public class JsonReader {
    public static JSONObject readJsonData(String filePath) {
        JSONParser parser = new JSONParser();
        try {
            InputStream inputStream = JsonReader.class.getClassLoader().getResourceAsStream(filePath);
            if (inputStream == null) {
                throw new FileNotFoundException("File not found: " + filePath);
            }
            return (JSONObject) parser.parse(new InputStreamReader(inputStream));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
