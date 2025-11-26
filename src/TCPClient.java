import java.net.*;
import java.io.*;

public class TCPClient {
    public static void main(String[] args) {
        Socket socket =  null;
        try {
            socket = new Socket("localhost", 1234);

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            out.println("안녕하세요!");
            String serverMessage = in.readLine();
            System.out.println("Server: " + serverMessage);

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}