import java.net.InetAddress;
import java.net.UnknownHostException;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) throws UnknownHostException {
        InetAddress local = InetAddress.getLocalHost();
        System.out.println(local);

        System.out.println("Local Host: " + local);
        System.out.println("Local HostAddress: " + local.getHostAddress());
        System.out.println("Local HostName: " + local.getHostName());

        InetAddress google = InetAddress.getByName("www.naver.com");
        System.out.println("NAVER IP: " + google);

        InetAddress[] addresses = InetAddress.getAllByName("www.naver.com");
        for (InetAddress addr : addresses) {
            System.out.println("NAVER Address: " + addr);
        }
    }
}
