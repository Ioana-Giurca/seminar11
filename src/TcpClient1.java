import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TcpClient1 {

    public TcpClient1(){
    }

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 3008);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader((socket.getInputStream())));
        out.println("Hello User");
        String response = in.readLine();
        System.out.println(response);
        socket.close();
    }
}
