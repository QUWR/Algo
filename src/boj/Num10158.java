package boj;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Num10158 {

    static int w;
    static int h;
    static int p;
    static int q;
    static int t;
    static int[] dx = {1, 1, -1, -1};
    static int[] dy = {1, -1, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        w = Integer.parseInt(st.nextToken());
        h = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        p = Integer.parseInt(st.nextToken());
        q = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        t = Integer.parseInt(st.nextToken());

        int x = (p + t) % (2 * w);
        if (x > w) {
            x = 2 * w - x;
        }

        int y = (q + t) % (2 * h);
        if (y > h) {
            y = 2 * h - y;
        }

        System.out.println(x + " " + y);
    }
}
