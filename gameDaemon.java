import java.net.*;

public class gameDaemon {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(42212);

            while (true) {
                Socket clientSocket = serverSocket.accept();

                gameThread gt = new gameThread(clientSocket);
                gt.start(); // multithreading happens here
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
