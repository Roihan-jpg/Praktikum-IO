import java.io.*;

public class JavaOutputStream {
    public static void main(String args[]) {
        if (args.length != 2) { 
            System.err.println("Gunakan format: java JavaOutputStream <file_sumber> <file_tujuan>");
            return;
        }
        
        String source = args[0];
        String destination = args[1];
        
        try {
            InputStream input = new FileInputStream(source); 
            System.out.println("Membuka " + source + " untuk dibaca.");
            
            OutputStream output = new FileOutputStream(destination); 
            System.out.println("Membuka " + destination + " untuk ditulis.");
            
            int data = input.read();
            while (data != -1) {
                output.write(data);
                data = input.read();
            }
            
            input.close();
            output.close();
            System.out.println("Proses copy selesai. I/O streams ditutup.");
            
        } catch (IOException ioe) {
            System.err.println("I/O error - " + ioe);
        }
    }
}