import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;

        while ((line = br.readLine()) != null && !line.equals("0")) {
            int width = 1;

            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);
                if (ch == '1') {
                    width += 2;
                } else if (ch == '0') {
                    width += 4;
                } else {
                    width += 3;
                }

                width++;
            }

            System.out.println(width);
        }
    }
}