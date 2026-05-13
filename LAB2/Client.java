import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client{
    public static void main(String[] args) {
        try {
            Socket c= new Socket("localhost", 6000);
            System.out.println("Connected with Server");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(c.getInputStream()));

            PrintWriter out = new PrintWriter(
                    c.getOutputStream(), true); 

            System.out.println("Sending message...");

            out.println("Hi I am Client");

            String msg = in.readLine();   

            System.out.println("Server says: " + msg);

            c.close();

        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}