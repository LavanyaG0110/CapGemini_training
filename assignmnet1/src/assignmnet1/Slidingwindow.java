package assignmnet1;
import java.util.*;
//public class Slidingwindow {
//
//	    public static String shortestWindow(String S, String[] P) {
//
//	        int k = P.length;
//
//	        // Each occurrence stored as: {startIndex, endIndex, patternId}
//	        List<int[]> occ = new ArrayList<>();
//
//	        // 1. Find all occurrences of each pattern
//	        for (int i = 0; i < k; i++) {
//	            String pat = P[i];
//	            int idx = S.indexOf(pat);
//
//	            while (idx != -1) {
//	                occ.add(new int[]{idx, idx + pat.length() - 1, i});
//	                idx = S.indexOf(pat, idx + 1);
//	            }
//	        }
//
//	        // 2. If any pattern never appeared, return -1
//	        boolean[] seen = new boolean[k];
//	        for (int[] o : occ) {
//	            seen[o[2]] = true;
//	        }
//	        for (boolean s : seen) {
//	            if (!s) return "-1";
//	        }
//
//	        // 3. Sort occurrences by starting index
//	        occ.sort(Comparator.comparingInt(a -> a[0]));
//
//	        // 4. Sliding window over occurrences
//	        int[] count = new int[k];
//	        int covered = 0;
//	        int left = 0;
//
//	        int bestLen = Integer.MAX_VALUE;
//	        int bestStart = -1;
//	        int bestEnd = -1;
//
//	        for (int right = 0; right < occ.size(); right++) {
//
//	            int patternId = occ.get(right)[2];
//	            if (count[patternId]++ == 0) {
//	                covered++;
//	            }
//
//	            // Try to shrink window when all patterns are covered
//	            while (covered == k) {
//
//	                int start = occ.get(left)[0];
//	                int end = 0;
//
//	                // Find farthest ending index in current window
//	                for (int i = left; i <= right; i++) {
//	                    end = Math.max(end, occ.get(i)[1]);
//	                }
//
//	                if (end - start + 1 < bestLen) {
//	                    bestLen = end - start + 1;
//	                    bestStart = start;
//	                    bestEnd = end;
//	                }
//
//	                int leftPatternId = occ.get(left)[2];
//	                if (--count[leftPatternId] == 0) {
//	                    covered--;
//	                }
//	                left++;
//	            }
//	        }
//
//	        // 5. Return result
//	        return bestStart == -1 ? "-1" : S.substring(bestStart, bestEnd + 1);
//	    }
//
//	    // Example usage
//	    public static void main(String[] args) {
//	        String S = "abdcabxycabca";
//	        String[] P = {"cab", "xy", "bca"};
//
//	        System.out.println(shortestWindow(S, P)); // xycabca
//	    }
//	}
//
//




























// 
import java.util.*;

public class Slidingwindow {

    static class Occurrence {
        int start, end, pid;
        Occurrence(int s, int e, int p) {
            start = s;
            end = e;
            pid = p;
        }
    }

    public static void findWindows(String S, String[] P) {

        List<Occurrence> occ = new ArrayList<>();

        // STEP 1: Find all occurrences
        for (int i = 0; i < P.length; i++) {
            String pat = P[i];
            for (int j = 0; j + pat.length() <= S.length(); j++) {
                if (S.substring(j, j + pat.length()).equals(pat)) {
                    occ.add(new Occurrence(j, j + pat.length() - 1, i));
                }
            }
        }

        if (occ.isEmpty()) {
            System.out.println("-1");
            return;
        }

        // STEP 2: Sort by start index
        occ.sort(Comparator.comparingInt(o -> o.start));

        // STEP 3: Sliding Window
        int[] freq = new int[P.length];
        int formed = 0, left = 0;

        int minLen = Integer.MAX_VALUE;
        int shortestL = 0, shortestR = 0;

        int validL = -1, validR = -1;
        boolean validStored = false;

        for (int right = 0; right < occ.size(); right++) {

            Occurrence r = occ.get(right);
            if (freq[r.pid] == 0) formed++;
            freq[r.pid]++;

            // When all patterns are covered
            while (formed == P.length) {

                Occurrence l = occ.get(left);
                int windowStart = l.start;
                int windowEnd = r.end;

                // Store first valid window
                if (!validStored) {
                    validL = windowStart;
                    validR = windowEnd;
                    validStored = true;
                }

                // Update shortest window
                int len = windowEnd - windowStart + 1;
                if (len < minLen) {
                    minLen = len;
                    shortestL = windowStart;
                    shortestR = windowEnd;
                }

                // Shrink window
                freq[l.pid]--;
                if (freq[l.pid] == 0) formed--;
                left++;
            }
        }

        // OUTPUT
        if (!validStored) {
            System.out.println("-1");
        } else {
            System.out.println("Valid window: \"" +
                    S.substring(validL, validR + 1) + "\"");
            System.out.println("Shortest window: \"" +
                    S.substring(shortestL, shortestR + 1) + "\"");
        }
    }

    public static void main(String[] args) {
        String S = "abdcabxycabca";
        String[] P = {"cab", "xy", "bca"};

        findWindows(S, P);
    }
}

