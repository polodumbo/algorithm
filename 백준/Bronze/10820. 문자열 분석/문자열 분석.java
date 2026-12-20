import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        String str;
        
        while ((str = br.readLine()) != null) {
            int lower = 0;
            int upper = 0;
            int digit = 0;
            int space = 0;
            
            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                
                if (ch >= 'a' && ch <= 'z') {
                    lower++;
                } else if (ch >= 'A' && ch <= 'Z') {
                    upper++;
                } else if (ch >= '0' && ch <= '9') {
                    digit++;
                } else if (ch == ' ') {
                    space++;
                }
            }
            
            sb.append(lower).append(' ')
                    .append(upper).append(' ')
                    .append(digit).append(' ')
                    .append(space).append('\n');
        }
        
        System.out.print(sb);
    }
}