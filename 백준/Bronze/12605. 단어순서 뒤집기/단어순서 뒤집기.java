import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine().trim());
        for (int i = 1; i <= n; i++) {
            String[] words = br.readLine().split(" ");

            sb.append("Case #")
                    .append(i)
                    .append(": ");
            for (int j = words.length - 1; j >= 0; j--) {
                sb.append(words[j]);
                if (j > 0) {
                    sb.append(' ');
                }
            }
            sb.append('\n');
        }

        System.out.print(sb);
    }
}