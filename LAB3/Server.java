import java.io.*;
import java.net.*;

public class Server {
    static  int client_count=0;
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(6000);
            System.out.println("Server Starting...");
            
            while (true) { 
                Socket socket = server.accept();
                client_count++;
                System.out.println("Client"+client_count+"Connected");
                
                ClientHandler clientHandler=new ClientHandler(socket,client_count);
                new Thread(clientHandler).start();
                
            }
            
          

        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}

class ClientHandler implements Runnable
{
    Socket socket; 
    DataInputStream din; 
    DataOutputStream dout; 
    BufferedReader br; 

    int client_number;

    public ClientHandler(Socket socket ,int client_number)
    {
        try
        {
          this.socket=socket;
        this.client_number=client_number;
       this.din = new DataInputStream(socket.getInputStream()); 
     this.dout = new DataOutputStream(socket.getOutputStream());
     this.br = new BufferedReader(new InputStreamReader(System.in));

        }
         catch (IOException e)
    {
        System.out.println(e);
        }
        
    }
@Override 

public void run ()
{
    String str="", str2="";
    try 
    {
        while (!str.equals("exit"))
        {
            str=(String)din.readUTF();
            System.out.println("Client:"+client_number+":"+str);
            str2=br.readLine();
            dout.writeUTF(str2);
            dout.flush();
        }
    }
    catch(IOException e)
    {
        System.out.println(e);
    }

    finally
    {
       try
       {
        din.close();
        dout.close();
        socket.close();
       }
       catch(IOException e)
    {
        System.out.println(e);
    }
        
    }


}

}