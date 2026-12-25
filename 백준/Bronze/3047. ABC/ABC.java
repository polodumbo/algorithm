import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int[] numArr = new int[3];
        
        for (int i = 0; i < 3; i++) {
            numArr[i] = Integer.parseInt(st.nextToken());
        }
        
        Arrays.sort(numArr);
        
        String order = br.readLine().trim();
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < 3; i++) {
            char ch = order.charAt(i);
            
            if (i > 0) {
                sb.append(' ');
            }
            
            sb.append(numArr[ch - 'A']);
        }
        
        System.out.println(sb);
    }
}