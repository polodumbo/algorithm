import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        Telecom y = new Telecom(30, 10);
        Telecom m = new Telecom(60, 15);

        int Y = 0;
        int M = 0;

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; i++) {
            int sec = Integer.parseInt(st.nextToken());

            Y += y.calculateFee(sec);
            M += m.calculateFee(sec);
        }

        if (Y < M) {
            sb.append("Y ").append(Y);
        } else if (M < Y) {
            sb.append("M ").append(M);
        } else {
            sb.append("Y M ").append(Y);
        }

        System.out.println(sb.toString());
    }

    public static class Telecom {
        int time = 0;
        int price = 0;

        public Telecom(int time, int price) {
            this.time = time;
            this.price = price;
        }

        public int calculateFee(int sec) {
            sec++;
            int fee = (sec / time) * price;

            if (sec % time > 0) {
                fee += price;
            }

            return fee;
        }
    }
}