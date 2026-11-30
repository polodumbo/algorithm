import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st;

        for (int i = 0; i < N; i++) {
            int S = Integer.parseInt(br.readLine());
            String maxSchool = "";
            int maxL = 0;

            for (int j = 0; j < S; j++) {
                st = new StringTokenizer(br.readLine());
                String school = st.nextToken();
                int L = Integer.parseInt(st.nextToken());

                if (maxL < L) {
                    maxSchool = school;
                    maxL = L;
                }
            }

            sb.append(maxSchool).append('\n');
        }

        System.out.println(sb.toString());
    }
}