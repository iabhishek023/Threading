import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class MultiServer {

    public void run(){

    }

    public Consumer<Socket> getConsumer(){
        return(clientSocket)->{

            try {
                PrintWriter toClient= new PrintWriter(clientSocket.getOutputStream());
                toClient.println("Hello from the server");
                toClient.close();
                clientSocket.close();

            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        };
    }

    public static void main(String[] args) {
        int port=8010;
        MultiServer server=new MultiServer();
        try{
            ServerSocket serverSocket=new ServerSocket(port);
            serverSocket.setSoTimeout(10000);
            System.out.println("Server is listening to the port"+ port);
            while(true){
                Socket acceptedSocket= serverSocket.accept();
                Thread thread=new Thread(()->server.getConsumer().accept(acceptedSocket));

            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
