import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String input = br.readLine();

        boolean[] blocked = new boolean[26];
        String forbidden = "CAMBRIDGE";
        for (int i = 0; i < forbidden.length(); i++) {
            blocked[forbidden.charAt(i) - 'A'] = true;
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (!blocked[c - 'A']) {
                sb.append(c);
            }
        }
        
        System.out.println(sb.toString());
    }
}