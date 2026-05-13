import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client_222311073 {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 6000);
            DataInputStream din = new DataInputStream(socket.getInputStream());
            DataOutputStream dout = new DataOutputStream(socket.getOutputStream());
            Scanner sc = new Scanner(System.in);

            System.out.println("Friend's Talk Group");
            System.out.print("Enter your name: ");
            String name = sc.nextLine();
            dout.writeUTF(name);

           
            Thread receive = new Thread(new Runnable() {
                public void run() {
                    try {
                        while (true) {
                            System.out.println("\n" + din.readUTF());
                            System.out.print("You : ");
                        }
                    } catch (Exception e) {
                        System.out.println("\nDisconnected from server.");
                    }
                }
            });

            
            Thread send = new Thread(new Runnable() {
                public void run() {
                    try {
                        while (true) {
                            String msg = sc.nextLine();
                            dout.writeUTF(msg);
                            dout.flush();

                            if (msg.equalsIgnoreCase("exit")) {
                                socket.close();
                                break;
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Connection closed.");
                    }
                }
            });

            receive.start();
            send.start();

            System.out.print("You : ");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
