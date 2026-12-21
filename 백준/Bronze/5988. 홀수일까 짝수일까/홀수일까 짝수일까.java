import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        for (int i = 0; i < N; i++) {
            BigInteger b = new BigInteger(br.readLine());

            if (b.testBit(0)) {
                sb.append("odd");
            } else {
                sb.append("even");
            }
            sb.append('\n');
        }

        System.out.println(sb);
    }
}