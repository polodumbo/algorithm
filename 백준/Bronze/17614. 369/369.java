import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int count = 0;

        for (int i = 2; i <= N; i++) {
            int n = i;

            while (n != 0) {
                if (n % 10 == 3 || n % 10 == 6 || n % 10 == 9) {
                    count++;
                }

                n /= 10;
            }
        }

        System.out.println(count);
    }
}