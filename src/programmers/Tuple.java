package programmers;

import java.util.*;

public class Tuple {


    static class Solution {
        public int[] solution(String s) {
            String trimmed = s.substring(2, s.length() - 2);
            String[] arr = trimmed.split("\\},\\{");
            Arrays.sort(arr, (a, b) -> a.length() - b.length());

            int n = arr.length;
            int m = arr[n-1].length();

            int[] result = new int[n];
            Set<Integer> nums = new HashSet<>();

            for(int i = 0; i < n; i++) {
                String[] temp = arr[i].split(",");
                for(int j = 0; j <= i; j++) {
                    int a = Integer.parseInt(temp[j]);
                    if(!nums.contains(a)) {
                        result[i] = a;
                        nums.add(a);
                        break;
                    }
                }
            }

            return result;
        }
    }
}
