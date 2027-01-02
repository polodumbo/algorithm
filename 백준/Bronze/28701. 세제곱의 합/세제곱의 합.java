import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        long sum = (long) N * (N + 1) / 2;
        long sumSquared = sum * sum;

        StringBuilder sb = new StringBuilder();
        sb.append(sum).append('\n');
        sb.append(sumSquared).append('\n');
        sb.append(sumSquared);

        System.out.println(sb);
    }
}