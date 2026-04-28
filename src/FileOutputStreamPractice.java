import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamPractice {
    public static void main(String[] args){
        try {
            FileOutputStream fos = new FileOutputStream("text.txt");
            fos.write('A');
            fos.write(65);
            fos.write('\n');
            System.out.println("AA 저장됨!");

            String str = "Hello, World!\n";
            fos.write(str.getBytes());
            System.out.println("문자열 저장됨!");

            fos.close();
        } catch (FileNotFoundException e) {
            System.out.println("파일이 없습니다.");
        } catch (IOException e) {
            System.out.println("입출력이 잘못되었습니다.");
        }


    }
}
