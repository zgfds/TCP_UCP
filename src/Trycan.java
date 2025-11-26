import java.io.IOException;

public class Trycan {
    public static void main(String[] args) {
        try {
            try {
                int result = 10 / 0;
            } catch (ArithmeticException e) {
                throw new IOException("입출력 오류 발생", e);
            }
        } catch (IOException e) {
            System.out.println("원인 예외: " + e.getCause());
            e.printStackTrace();
        }
    }
}
