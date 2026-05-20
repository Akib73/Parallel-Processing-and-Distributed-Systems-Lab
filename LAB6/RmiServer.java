import java.rmi.RemoteException;
import java.rmi.registry.*;
import java.rmi.server.UnicastRemoteObject;


public class RmiServer extends UnicastRemoteObject implements RemoteInterface {

    public RmiServer() throws RemoteException {
        
    };  

    @Override
    public String Wellcome() throws RemoteException {
        return "Hello Client, How are you?";
    }

    public static void main(String[] args) {
        try {
            RmiServer serverRMI = new RmiServer();

            Registry registry = LocateRegistry.createRegistry(5099);
            registry.bind("Welcome", serverRMI);

            System.out.println("Server started waiting for client call....");
        } catch (Exception e) {
           System.err.println(e);
        }
    }
}