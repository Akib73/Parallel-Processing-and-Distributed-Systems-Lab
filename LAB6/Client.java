import java.rmi.registry.*;

public class Client {

    public static void main(String[] args) {
        try {
            
            Registry registry = LocateRegistry.getRegistry("localhost", 5099);

            
            RemoteInterface stub = (RemoteInterface) registry.lookup("Welcome");

            
            String message = stub.Wellcome();

            System.out.println("Server says: " + message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}