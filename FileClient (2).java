import java.io.*;
import java.net.*;

public class FileClient(2) {
    public static void main(String[] args) {
        String serverAddress = "localhost";
        int port = 5000;
        String filePath ="C:/swadhi/FileClient(2).java";

        try {
            Socket socket = new Socket(serverAddress, port);
            System.out.println("Connected to server");

            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            FileInputStream fis = new FileInputStream(filePath);

            // Send file name
            dos.writeUTF(new File(filePath).getName());

            // Send file data
            int bytes;
            byte[] buffer = new byte[4096];

            while ((bytes = fis.read(buffer)) != -1) {
                dos.write(buffer, 0, bytes);
            }

            System.out.println("File sent successfully");

            fis.close();
            dos.close();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
