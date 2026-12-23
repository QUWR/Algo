package boj;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Num1034 {

    static int n;
    static int m;
    static int k;
    static int result = 0;
    static Map<String, Integer> map;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        map = new HashMap<>();

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        for(int i = 0; i < n; i++) {
            String key = br.readLine();
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        k = Integer.parseInt(br.readLine());

        for(Map.Entry<String, Integer> entry: map.entrySet()) {
            if(entry.getValue() > result) {
                int cnt = getCnt(entry.getKey());
                if(cnt <= k && (k - cnt) %2 == 0) {
                    result =  entry.getValue();
                }
            }
        }

        System.out.println(result);

    }

    static int getCnt(String key) {
        int cnt = 0;
        for(int i = 0; i < m; i++) {
            if(key.charAt(i) == '0') cnt++;
        }

        return cnt;
    }
}
