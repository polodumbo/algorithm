import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String N = br.readLine();
        int mid = N.length() / 2;
        int left = 0;
        int right = 0;

        for (int i = 0; i < mid; i++) {
            left += N.charAt(i) - '0';
            right += N.charAt(i + mid) - '0';
        }

        System.out.println(left == right ? "LUCKY" : "READY");
    }
}