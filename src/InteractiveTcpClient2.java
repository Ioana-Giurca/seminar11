import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class InteractiveTcpClient2 {
    public InteractiveTcpClient2() {
    }

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 3008);
        BufferedReader serverIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter serverOut = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

        while(true) {
            System.out.print("Client2: ");
            String userMessage = userInput.readLine();
            if (userMessage.equalsIgnoreCase("exit")) {
                socket.close();
                return;
            }

            serverOut.println(userMessage);
            String response = serverIn.readLine();
            System.out.println("Server: " + response);
        }
    }
}
