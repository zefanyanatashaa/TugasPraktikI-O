import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LatihanB {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Masukkan kalimat: ");
        String line = reader.readLine();
        
        if (line == null || line.trim().isEmpty()) {
            System.out.println("Jumlah kata: 0");
        } else {
            String[] words = line.trim().split("\\s+");
            System.out.println("Jumlah kata: " + words.length);
        }
    }
}
