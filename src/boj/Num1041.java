package boj;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Num1041 {

    static long n;

    public static void main(String[] args) throws IOException {
        int[] arr = new int[6];
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());

        st = new  StringTokenizer(br.readLine());
        for(int i = 0; i < 6 ; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        long result = 0;
        if(n == 1) {
            Arrays.sort(arr);
            result = arr[0] + arr[1] + arr[2] + arr[3] + arr[4];
        } else {
            long[] minFaces = new long[3];
            minFaces[0] = Math.min(arr[0], arr[5]);
            minFaces[1] = Math.min(arr[1], arr[4]);
            minFaces[2] = Math.min(arr[2], arr[3]);
            Arrays.sort(minFaces);

            long min = minFaces[0];
            long sec = minFaces[0] + minFaces[1];
            long third = minFaces[0] + minFaces[1] + minFaces[2];

            result = third * 4 + sec * (n - 1) * 4 + min * (n - 2) * (n - 1) * 4 + min * (n - 2) * (n - 2) + sec * (n - 2) * 4;

        }
        System.out.println(result);
    }
}
