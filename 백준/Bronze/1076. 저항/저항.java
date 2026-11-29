import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class Main {
    private static final List<String> COLORLIST = List.of("black", "brown", "red", "orange", "yellow",
            "green", "blue", "violet", "grey", "white");

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        long answer = COLORLIST.indexOf(br.readLine()) * 10;
        answer += COLORLIST.indexOf(br.readLine());
        answer *= (long) Math.pow(10, COLORLIST.indexOf(br.readLine()));

        System.out.println(answer);
    }
}