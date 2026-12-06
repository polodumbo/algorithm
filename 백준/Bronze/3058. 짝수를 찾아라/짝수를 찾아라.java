import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;

        for (int i = 0; i < T; i++) {
            st = new StringTokenizer(br.readLine());
            int evenTotal = 0;
            int min = Integer.MAX_VALUE;

            while (st.hasMoreTokens()) {
                int n = Integer.parseInt(st.nextToken());

                if (n % 2 == 0) {
                    evenTotal += n;
                    min = Math.min(min, n);
                }
            }

            sb.append(evenTotal).append(' ').append(min).append('\n');
        }

        System.out.println(sb);
    }
}