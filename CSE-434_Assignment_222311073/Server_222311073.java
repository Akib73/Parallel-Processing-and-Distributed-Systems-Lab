import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Server_222311073 {

    static ArrayList<ClientHandeler1> client_list = new ArrayList<>();

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(6000);
            System.out.println("Friend's Talk Group");
            System.out.println("Waiting for Clients to Join...");

            while (true) {
                Socket s = ss.accept();
                ClientHandeler1 obj1 = new ClientHandeler1(s);
                client_list.add(obj1);
                new Thread(obj1).start();
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class ClientHandeler1 implements Runnable {

    Socket s;
    DataInputStream din;
    DataOutputStream dout;
    String client_name;

    public ClientHandeler1(Socket demo) {
        this.s = demo;

        try {
            din = new DataInputStream(s.getInputStream());
            dout = new DataOutputStream(s.getOutputStream());

            client_name = din.readUTF();
            String Msg22="Wellcome To Friend's Talk";

            System.out.println(client_name + " is joining the server");
            dout.writeUTF(Msg22);

            publish(client_name + " joined the chat", this);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @Override
    public void run() {
        String msg;

        try {
            while (true) {
                msg = din.readUTF();

                if (msg.equalsIgnoreCase("exit")) {
                    System.out.println(client_name + " Disconnected");
                    publish(client_name + " left the group", this);
                    Server_222311073.client_list.remove(this);
                    s.close();
                    break;
                }

                System.out.println(client_name + ": " + msg);
                publish(client_name + ": " + msg, this);
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    
    void publish(String msg1, ClientHandeler1 sender) {

        for (ClientHandeler1 client : Server_222311073.client_list) {
            try {
                if (client != sender) {
                    client.dout.writeUTF(msg1);
                    client.dout.flush();
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
