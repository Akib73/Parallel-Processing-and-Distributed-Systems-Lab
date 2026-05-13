
import java.net.Socket;

public class Client {

    public static void main(String[] args) {
        try {
            Socket ob1 = new Socket("localhost", 5000);

            if (ob1.isConnected()) {
                System.out.println("Connected With Server");

            } else {
                System.out.println("Server is  Busy");
            }

        } catch (Exception e) {
            System.err.println("Client Error:" + e);
        }

    }

}
