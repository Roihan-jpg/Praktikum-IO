import java.io.*;

public class JavaInputStream {
    public static void main(String args[]) {
        if (args.length != 1) {
            System.err.println("Gunakan format: java JavaInputStream <nama_file>");
            return;
        }
        try {
            InputStream fileInput = new FileInputStream(args[0]);
            int data = fileInput.read();
            
            while (data != -1) {
                System.out.print((char)data);
                data = fileInput.read();
            }
            fileInput.close();
            System.out.println();
            
        } catch (IOException ioe) {
            System.err.println("I/O error - " + ioe);
        }
    }
}