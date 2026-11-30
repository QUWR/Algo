package boj;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Num2492 {

    static int n;
    static int m;
    static int t;
    static int k;
    static int[][] loc;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        t = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        loc = new int[t][2];


        for (int i = 0; i < t; i++) {
            st = new StringTokenizer(br.readLine());
            loc[i][0] = Integer.parseInt(st.nextToken());
            loc[i][1] = Integer.parseInt(st.nextToken());
        }

        int maxCount = -1;
        int bestX = 0;
        int bestY = 0;

        for (int i = 0; i < t; i++) {
            for (int j = 0; j < t; j++) {
                int sx = loc[i][0];
                int sy = loc[j][1];

                if (sx + k > n) sx = n - k;
                if (sx < 0) sx = 0;
                if (sy > m) sy = m;
                if (sy - k < 0) sy = k;

                int count = 0;
                for (int idx = 0; idx < t; idx++) {
                    int gx = loc[idx][0];
                    int gy = loc[idx][1];

                    if (sx <= gx && gx <= sx + k && sy - k <= gy && gy <= sy) {
                        count++;
                    }
                }

                if (count > maxCount) {
                    maxCount = count;
                    bestX = sx;
                    bestY = sy;
                }
            }
        }

        System.out.println(bestX + " " + bestY);
        System.out.println(maxCount);
    }
}