import java.io.*;
import java.net.*;

public class MultiProcessServer {
    public static void main(String[] args) {
        int portNumber = 8080; // Change this to your desired port number
        
        try (ServerSocket serverSocket = new ServerSocket(portNumber)) {
            System.out.println("Server is listening on port " + portNumber);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected");

                ProcessBuilder processBuilder = new ProcessBuilder("java", "ClientHandler");
                processBuilder.redirectErrorStream(true);
                Process clientProcess = processBuilder.start();

                redirectStream(clientSocket.getInputStream(), clientProcess.getOutputStream());
                redirectStream(clientProcess.getInputStream(), clientSocket.getOutputStream());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Copies one way until that side is finished, then closes the other end. Closing the input of
    // the handler process is what tells it that its client has left, so that it can stop.
    private static void redirectStream(InputStream input, OutputStream output) {
        new Thread(() -> {
            try (input; output) {
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = input.read(buffer)) != -1) {
                    output.write(buffer, 0, bytesRead);
                    output.flush();
                }
            } catch (IOException e) {
                System.out.println("Connection closed: " + e.getMessage());
            }
        }).start();
    }
}
