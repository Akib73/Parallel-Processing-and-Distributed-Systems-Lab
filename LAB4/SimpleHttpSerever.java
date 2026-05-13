import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class SimpleHttpSerever {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/Info", new InfoHandler());
        server.start();
        System.out.println("Server Running on 8080 Port");

    }

    static class InfoHandler implements HttpHandler
    {
        @Override
        public void handle (HttpExchange exchange)
        throws IOException
        {
            exchange.getResponseHeaders().set("Content-Type","Text/plain");
            exchange.sendResponseHeaders(200,0);
            OutputStream os =exchange.getResponseBody();
            String str="Hello I am Akib .ID:222311073";
            os.write(str.getBytes());
            os.close();
            exchange.close();

        }

    }


}
