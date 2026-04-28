import java.io.FileReader;
import java.io.Reader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileInput {
    public static void main(String[] args) {
        try (Reader fis = new FileReader("text.txt")) {
            int one;

            while ((one = fis.read()) != -1) {
                System.out.print((char)one);
            }
            System.out.println("데이터 로딩 완료.");

            fis.close();

        }
        catch (FileNotFoundException e) { throw new RuntimeException(e); }
        catch (IOException e) { throw new RuntimeException(e); }
    }
}
