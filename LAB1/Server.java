import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) {
        try {
            ServerSocket ob1 = new ServerSocket(5000);
            System.out.println("Server Starting......");

            Socket ob2 = ob1.accept();

            System.out.println("Client Connected is Sucessfully ");

            ob1.close();

        } 
        
        catch (Exception e) {
            
        System.err.println (" Srever Error"+e);

        }

    }
}
