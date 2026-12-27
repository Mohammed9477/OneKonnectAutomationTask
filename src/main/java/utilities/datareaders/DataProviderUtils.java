package utilities.datareaders;

import org.testng.annotations.DataProvider;
import utilities.config.LoadProperties;

import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;

public class DataProviderUtils {

    @DataProvider(name = "LoginData")
    public static Iterator<Object[]> LoginData() throws IOException {
        return readData(validateFilePath(LoadProperties.LoginDataPath));
    }

    @DataProvider(name = "FormData")
    public static Iterator<Object[]> formData() throws IOException {
        return readData(validateFilePath(LoadProperties.FormDataPath));
    }

    private static String validateFilePath(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }
        return filePath.trim();
    }

    private static Iterator<Object[]> readData(String filePath) throws IOException {
        String lower = filePath.toLowerCase(Locale.ROOT);
        if (lower.endsWith(".json")) {
            return JSONReaderUtil.readJson(filePath);
        }
        throw new IllegalArgumentException("Unsupported data format: " + filePath);
    }
}
