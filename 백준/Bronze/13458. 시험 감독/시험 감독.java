import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        StringTokenizer stA = new StringTokenizer(br.readLine());
        StringTokenizer stBC = new StringTokenizer(br.readLine());
        int B = Integer.parseInt(stBC.nextToken());
        int C = Integer.parseInt(stBC.nextToken());

        long result = 0;

        while (stA.hasMoreTokens()) {
            int A = Integer.parseInt(stA.nextToken());

            // 총감독관
            A -= B;
            result++;

            // 부감독관
            if (A > 0) {
                result += (A + C - 1) / C;
            }
        }

        System.out.println(result);
    }
}