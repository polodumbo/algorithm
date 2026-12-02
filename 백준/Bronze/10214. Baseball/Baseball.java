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
            int yonsei = 0;
            int korea = 0;

            for (int j = 0; j < 9; j++) {
                st = new StringTokenizer(br.readLine());
                int Y = Integer.parseInt(st.nextToken());
                int K = Integer.parseInt(st.nextToken());

                yonsei += Y;
                korea += K;
            }

            if (yonsei > korea) {
                sb.append("Yonsei\n");
            } else if (yonsei < korea) {
                sb.append("Korea\n");
            } else {
                sb.append("Draw\n");
            }
        }

        System.out.println(sb);
    }
}