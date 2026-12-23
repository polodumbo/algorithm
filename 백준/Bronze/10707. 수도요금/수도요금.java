import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int A = Integer.parseInt(br.readLine().trim());
        int B = Integer.parseInt(br.readLine().trim());
        int C = Integer.parseInt(br.readLine().trim());
        int D = Integer.parseInt(br.readLine().trim());
        int P = Integer.parseInt(br.readLine().trim());

        int costX = A * P;
        int costY = (P <= C) ? B : B + (P - C) * D;

        System.out.println(Math.min(costX, costY));
    }
}