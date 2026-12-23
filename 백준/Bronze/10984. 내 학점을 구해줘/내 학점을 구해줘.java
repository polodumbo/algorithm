import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());

        for (int i = 0; i < T; i++) {
            int N = Integer.parseInt(br.readLine());
            int totalC = 0;
            double totalG = 0.0;

            for (int j = 0; j < N; j++) {
                st = new StringTokenizer(br.readLine());
                int C = Integer.parseInt(st.nextToken());
                double G = Double.parseDouble(st.nextToken());

                totalC += C;
                totalG += C * G;
            }

            sb.append(totalC)
                    .append(' ')
                    .append(String.format("%.1f", totalG / totalC))
                    .append('\n');
        }

        System.out.println(sb);
    }
}