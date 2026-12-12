import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        int[] arr = new int[101];

        for (int i = 0; i < 3; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());

            for (int j = s; j < e; j++) {
                arr[j]++;
            }
        }

        int fee = 0;

        for (int n : arr) {
            if (n == 0) {
                continue;
            }

            if (n == 1) {
                fee += A;
            } else if (n == 2) {
                fee += B * n;
            } else if (n == 3) {
                fee += C * n;
            }
        }

        System.out.println(fee);
    }
}