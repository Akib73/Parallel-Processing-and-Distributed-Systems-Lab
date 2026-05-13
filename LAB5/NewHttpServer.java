
import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetSocketAddress;

public class NewHttpServer {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/Info", new InfoHandler());
        server.createContext("/pdf", new pdfHandler());
        server.createContext("/html", new HtmlHandler());
        server.start();
        System.out.println("Server Running on 8080 Port");
        System.out.println("   http://localhost:8080/info");
        System.out.println("   http://localhost:8080/pdf");
        System.out.println("   http://localhost:8080/html");
    }

    static class InfoHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange)
                throws IOException {
            exchange.getResponseHeaders().set("Content-Type", "Text/plain");
            exchange.sendResponseHeaders(200, 0);
            OutputStream os = exchange.getResponseBody();
            String str = "Hello I am Akib .ID:222311073";
            os.write(str.getBytes());
            os.close();
            exchange.close();

        }
    }

    static class pdfHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange)
                throws IOException {
            Headers h = exchange.getResponseHeaders();
            h.add("Content-Type", "CNS.pdf");
            File file = new File("C:/Users/DELL/Desktop/Lab5/CNS.pdf");
            byte[] bytearray = new byte[(int) file.length()];
            FileInputStream fis = new FileInputStream(file);
            BufferedInputStream bis = new BufferedInputStream(fis);

            bis.read(bytearray, 0, bytearray.length);
            bis.close();

            exchange.sendResponseHeaders(200, 0);

            OutputStream os = exchange.getResponseBody();
            os.write(bytearray, 0, bytearray.length);
            os.close();

        }

    }

    static class HtmlHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String htmlResponse = """
                
<html>
<head>
    <title>Simple Page</title>
    <meta charset="UTF-8">
</head>

<body style="font-family: Arial, sans-serif; text-align: center; margin-top: 50px; background-color: #f5f5f5;">

    <h1 style="color: #333;">Welcome to My Simple HTTP Server</h1>

    <p style="font-size: 18px; color: #555;">
        This is an example HTML response.
    </p>

    <a href="/pdf" 
       style="display: inline-block; margin-top: 20px; padding: 10px 20px; 
              background-color: #007BFF; color: white; text-decoration: none; 
              border-radius: 5px;">
        View Sample PDF
    </a>

</body>
</html>

                """;
            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, htmlResponse.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(htmlResponse.getBytes());
            os.close();
        }
    }
}
