import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(6000);
            System.out.println("Server Starting...");

            Socket socket = server.accept();
            System.out.println("Client Connected Successfully");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            System.out.println("Waiting for client message...");

            String msg = in.readLine(); 
            System.out.println("Client says: " + msg);

            out.println("Server received: " + msg); 

            socket.close();
            server.close();

        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}