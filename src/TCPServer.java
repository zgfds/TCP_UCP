import java.net.*;
import java.io.*;
import java.util.Scanner;

public class TCPServer {
    public static void main(String[] args) throws Exception {
        String myIp = new MyIp().getLocalIp();
        int port = 1234;

        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("✅ Server is running on " + myIp + ":" + port);

        Socket socket = serverSocket.accept();
        System.out.println("👥 Client connected: " + socket.getInetAddress().getHostAddress());

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner scanner = new Scanner(System.in);

        System.out.println("💬 Start chatting! (type 'exit' to quit)");

        // 두 스레드로 송신/수신 병렬 처리
        Thread receiveThread = new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {
                    if (msg.equalsIgnoreCase("exit")) break;
                    System.out.println("Client: " + msg);
                }
                System.out.println("Client disconnected.");
                System.exit(0);
            } catch (Exception e) {
                System.out.println("Connection closed.");
            }
        });

        receiveThread.start();

        // 서버에서 메시지 보내기
        while (true) {
            String sendMsg = scanner.nextLine();
            out.println(sendMsg);
            if (sendMsg.equalsIgnoreCase("exit")) break;
        }

        socket.close();
        serverSocket.close();
        scanner.close();
    }
}
