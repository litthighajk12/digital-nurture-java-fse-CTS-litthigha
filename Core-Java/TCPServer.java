import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {

    public static void main(String[] args) {

        try {

            ServerSocket serverSocket =
                    new ServerSocket(5000);

            System.out.println("Server Started");

            Socket socket =
                    serverSocket.accept();

            DataInputStream input =
                    new DataInputStream(
                            socket.getInputStream()
                    );

            DataOutputStream output =
                    new DataOutputStream(
                            socket.getOutputStream()
                    );

            String message = input.readUTF();

            System.out.println("Client: " + message);

            output.writeUTF("Hello from Server");

            socket.close();
            serverSocket.close();
        }

        catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}