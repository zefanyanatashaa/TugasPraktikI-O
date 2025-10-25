import java.io.*;

public class LatihanD {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Pemakaian: java CopyFileBinary sumber tujuan");
            return;
        }

        String sourceFile = args[0];
        String destFile = args[1];

        try (FileInputStream fis = new FileInputStream(sourceFile);
             FileOutputStream fos = new FileOutputStream(destFile)) {
            
            byte[] buffer = new byte[1024];
            int bytesRead;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, bytesRead, bytesRead);
            }
            
            System.out.println("File berhasil disalin ke: " + destFile);
        } catch (IOException e) {
            System.err.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}

