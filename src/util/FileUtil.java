package util;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class FileUtil {


    public static String read(String path) throws IOException {
        return Files.readString(Paths.get(path));
    }


    public static void write(String path, String content) throws IOException {
        Files.writeString(Paths.get(path), content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }


}
