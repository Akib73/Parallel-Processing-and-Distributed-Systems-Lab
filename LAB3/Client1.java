
import java.io.*;
import java.net.*;

public class Client1 {

    public static void main(String[] args) {

        try {
            Socket c = new Socket("localhost", 6000);

            String str = "", str2 = "";
            DataInputStream din = new DataInputStream(c.getInputStream());
            DataOutputStream dout = new DataOutputStream(c.getOutputStream());
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            while (!str.equals("exit")) {

                str2 = br.readLine();
                dout.writeUTF(str2);

                dout.flush();
                str = (String) din.readUTF();
                System.out.println("Server:" + str);
            }

            dout.close();
            c.close();

        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}
