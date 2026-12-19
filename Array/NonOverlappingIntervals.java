package Array;

import java.util.Arrays;

public class NonOverlappingIntervals {
    public static void main(String[] args) {
        NonOverlappingIntervals nonOverlappingIntervals = new NonOverlappingIntervals();
        System.out.println("NonOverlappingIntervals : " + nonOverlappingIntervals
                .eraseOverlapIntervalsDP(new int[][] { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 1, 3 } }));// 1
        System.out.println("NonOverlappingIntervals : "
                + nonOverlappingIntervals.eraseOverlapIntervalsDP(new int[][] { { 1, 2 }, { 1, 2 }, { 1, 2 } }));// 2
        System.out.println("NonOverlappingIntervals : "
                + nonOverlappingIntervals.eraseOverlapIntervalsDP(new int[][] { { 1, 2 }, { 2, 3 } }));// 0
        System.out.println("---------------------------------");
        System.out.println("NonOverlappingIntervals : " + nonOverlappingIntervals
                .eraseOverlapIntervalsDPBinarySearch(new int[][] { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 1, 3 } }));// 1
        System.out.println("NonOverlappingIntervals : " + nonOverlappingIntervals
                .eraseOverlapIntervalsDPBinarySearch(new int[][] { { 1, 2 }, { 1, 2 }, { 1, 2 } }));// 2
        System.out.println("NonOverlappingIntervals : "
                + nonOverlappingIntervals.eraseOverlapIntervalsDPBinarySearch(new int[][] { { 1, 2 }, { 2, 3 } }));// 0
        System.out.println("---------------------------------");
        System.out.println("NonOverlappingIntervals : " + nonOverlappingIntervals
                .eraseOverlapIntervalsGreedy(new int[][] { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 1, 3 } }));// 1
        System.out.println("NonOverlappingIntervals : "
                + nonOverlappingIntervals.eraseOverlapIntervalsGreedy(new int[][] { { 1, 2 }, { 1, 2 }, { 1, 2 } }));// 2
        System.out.println("NonOverlappingIntervals : "
                + nonOverlappingIntervals.eraseOverlapIntervalsGreedy(new int[][] { { 1, 2 }, { 2, 3 } }));// 0
    }

    // @formatter:off
    /*
     * https://leetcode.com/problems/non-overlapping-intervals/description/
     * 
     * Given an array of intervals intervals where intervals[i] = [starti, endi],
     * return the minimum number of intervals you need to remove to make the rest of
     * the intervals non-overlapping.
     * 
     * Note that intervals which only touch at a point are non-overlapping. For
     * example, [1, 2] and [2, 3] are non-overlapping.
     * 
     * 
     * 
     * Example 1:
     * 
     * Input:
     * int[][] intervals = new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}};
     * 
     * Output: 1
     * Explanation: [1,3] can be removed and the rest of the intervals are
     * non-overlapping.
     * Example 2:
     * 
     * Input:
     * int[][] intervals = new int[][]{{1, 2}, {1, 2}, {1, 2}};
     * 
     * Output: 2
     * Explanation: You need to remove two [1,2] to make the rest of the intervals
     * non-overlapping.
     * Example 3:
     * 
     * Input:
     * int[][] intervals = new int[][]{{1, 2}, {2, 3}};
     * 
     * Output: 0
     * Explanation: You don't need to remove any of the intervals since they're
     * already non-overlapping.
     */
    // @formatter:on

    // @formatter:off
    /**
     * 
     * | Approach            | Time         | Space     | Code Complexity   | Recommended?                                                   |
     * |---------------------|--------------|-----------|-------------------|----------------------------------------------------------------|
     * | DP (longest chain)  | O(n^2)       | O(n)      | Low               | ❌ too slow at max n; teaching only                            |
     * 
     * @param intervals
     * @return
     */
    // @formatter:on
    public int eraseOverlapIntervalsDP(int[][] intervals) {
        if (intervals.length == 0)
            return 0;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int n = intervals.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int best = 1;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (intervals[j][1] <= intervals[i][0])
                    dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            best = Math.max(best, dp[i]);
        }
        return n - best;
    }

    // @formatter:off
    /**
     * 
     * | Approach            | Time         | Space     | Code Complexity   | Recommended?                                                   |
     * |---------------------|--------------|-----------|-------------------|----------------------------------------------------------------|
     * | DP + binary search  | O(n log n)   | O(n)      | High              | ✅ acceptable; correct and fast but more code and O(n) memory  |
     * 
     * @param intervals
     * @return
     */
    // @formatter:on
    public int eraseOverlapIntervalsDPBinarySearch(int[][] intervals) {
        if (intervals.length == 0)
            return 0;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int n = intervals.length;
        int[] ends = new int[n];
        for (int i = 0; i < n; i++)
            ends[i] = intervals[i][1];

        int[] dp = new int[n];
        int best = 0;
        for (int i = 0; i < n; i++) {
            int idx = lastCompatible(ends, i - 1, intervals[i][0]);
            int take = 1 + (idx >= 0 ? dp[idx] : 0);
            int skip = (i > 0) ? dp[i - 1] : 0;
            dp[i] = Math.max(skip, take);
            best = Math.max(best, dp[i]);
        }
        return n - best;
    }

    private int lastCompatible(int[] ends, int hi, int target) {
        int lo = 0, idx = -1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (ends[mid] <= target) {
                idx = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return idx;
    }

    // @formatter:off
    /**
     * 
     * | Approach            | Time         | Space     | Code Complexity   | Recommended?                                                   |
     * |---------------------|--------------|-----------|-------------------|----------------------------------------------------------------|
     * | Greedy (sort by end)| O(n log n)   | O(1)      | Low               | ✅✅ best — optimal on both time and space, few lines          |
     * 
     * @param intervals
     * @return
     */
    // @formatter:on
    public int eraseOverlapIntervalsGreedy(int[][] intervals) {
        if (intervals.length == 0)
            return 0;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int removed = 0;
        int prevEnd = Integer.MIN_VALUE;
        for (int[] iv : intervals) {
            if (iv[0] >= prevEnd)
                prevEnd = iv[1];
            else
                removed++;
        }
        return removed;
    }
}

// @formatter:off
/*
 * ============================================================
 * NON-OVERLAPPING INTERVALS — DEEP DIVE EXPLANATION
 * ============================================================
 *
 * ============================================================
 * 1. PROBLEM STATEMENT
 * ============================================================
 * ------------------------------------------------------------
 * What is the Problem?
 * ------------------------------------------------------------
 * You are given a set of intervals. Some of them overlap. You must delete the
 * fewest possible intervals so that none of the ones left over overlap each
 * other. The problem asks for HOW MANY you delete, not WHICH ones.
 *
 * This is LeetCode 435 — Non-overlapping Intervals, difficulty MEDIUM.
 *
 * ------------------------------------------------------------
 * Input Format
 * ------------------------------------------------------------
 * int[][] intervals — an array of intervals, where each intervals[i] is a
 * two-element array [start, end] with start < end.
 *
 * ------------------------------------------------------------
 * Output Format
 * ------------------------------------------------------------
 * A single int: the minimum number of intervals to remove so the remaining
 * ones are pairwise non-overlapping.
 *
 * ------------------------------------------------------------
 * Constraints
 * ------------------------------------------------------------
 * 1 <= intervals.length <= 10^5
 * intervals[i].length == 2
 * -5 * 10^4 <= start < end <= 5 * 10^4
 *
 * ------------------------------------------------------------
 * What Exactly Needs to Be Computed?
 * ------------------------------------------------------------
 * Two intervals [a, b] and [c, d] overlap if they share more than just a
 * boundary point. Touching at an endpoint is ALLOWED: [1,2] and [2,3] do NOT
 * overlap. Formally, [a,b] and [c,d] are compatible when b <= c or d <= a.
 * You want the largest subset of mutually compatible intervals to KEEP; the
 * answer is n - (size of that largest subset).
 *
 * ------------------------------------------------------------
 * Quick Example
 * ------------------------------------------------------------
 * intervals = [[1,2],[2,3],[3,4],[1,3]]
 * Keep [1,2], [2,3], [3,4] — all compatible (they only touch). Remove [1,3],
 * which overlaps both [1,2] and [2,3]. Answer: 1.
 *
 * ============================================================
 * 2. INTUITION
 * ============================================================
 * ------------------------------------------------------------
 * Core Idea in Simple Terms
 * ------------------------------------------------------------
 * "Remove the minimum" is the mirror image of "keep the maximum." If you can
 * find the largest possible set of intervals that don't overlap, everything
 * else must go. So the real task is: pack in as many non-overlapping intervals
 * as possible, then subtract from the total.
 *
 * ------------------------------------------------------------
 * How a Human Reasons About It
 * ------------------------------------------------------------
 * This is the classic ACTIVITY SELECTION problem in disguise — imagine booking
 * a single meeting room and wanting to fit the most meetings.
 *   1. You have many meetings competing for one room.
 *   2. To fit the most, always commit to the meeting that FREES THE ROOM
 *      EARLIEST — the one with the smallest end time.
 *   3. Finishing early leaves the most remaining time for future meetings, so
 *      it never hurts to be greedy about the end time.
 *   4. Walk through meetings in order of end time. Take one if it starts at or
 *      after the room is free; otherwise it clashes and gets dropped.
 *   5. Every dropped meeting is one removal. Count them.
 *
 * The subtle leap is step 2: why sort by end and not by start? A meeting that
 * starts early but runs very long (say [1, 100]) hogs the room and blocks
 * everything. Sorting by end time protects you from that greedy trap.
 *
 * ------------------------------------------------------------
 * What Makes This Tricky?
 * ------------------------------------------------------------
 * | Challenge                         | Why it's tricky |
 * |-----------------------------------|-----------------|
 * | Choosing the sort key             | Sorting by start time gives wrong answers on cases like [[1,100],[2,3],[3,4]]; you must sort by END time |
 * | Boundary convention               | [1,2] and [2,3] touch but don't overlap — the comparison must be start >= prevEnd, not start > prevEnd |
 * | "Min removals" vs "max kept"      | The problem is phrased as removals, but the tractable formulation is maximizing the kept chain |
 * | Proving greedy is correct         | A local "earliest end" choice yielding a global optimum needs an exchange argument |
 * | Overlap != containment            | Overlap includes partial overlaps and full containment; a single end pointer handles both |
 *
 * ============================================================
 * 3. APPROACH OVERVIEW
 * ============================================================
 * | # | Approach            | Key Idea | Best Used When | Time | Space |
 * |---|---------------------|----------|----------------|------|-------|
 * | 1 | DP (longest chain)  | Sort by start; dp[i] = longest non-overlapping chain ending at i; answer = n - max(dp) | Teaching the reframing; small n | O(n^2) | O(n) |
 * | 2 | DP + binary search  | Sort by end; for each interval binary-search the latest compatible predecessor to extend the chain | Need DP structure but O(n^2) too slow | O(n log n) | O(n) |
 * | 3 | Greedy (sort by end) ✅ | Sort by end; sweep once, keep if start >= last kept end, else count a removal | Always — the intended solution | O(n log n) ✅ time-optimal | O(1) ✅ space-optimal |
 *
 * All three share the O(n log n) floor imposed by sorting (Approach 1 sorts
 * too, but its DP dominates at O(n^2)). The greedy wins outright: it matches
 * the best time and uses only O(1) extra space (aside from the sort), while
 * both DP variants carry an O(n) table. There's no trade-off to weigh here —
 * Approach 3 is best on both axes, so it's the one to reach for. Approaches 1
 * and 2 are worth understanding because they make the "maximize the kept chain"
 * idea explicit and generalize to the WEIGHTED version of the problem, which
 * greedy cannot solve.
 *
 * ============================================================
 * 4. DETAILED SOLUTIONS IN JAVA
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1: DP (Longest Non-overlapping Chain)
 * ------------------------------------------------------------
 * Algorithm, step by step:
 *   1. If the array is empty, return 0.
 *   2. Sort intervals by START time.
 *   3. dp[i] = max number of mutually non-overlapping intervals in a chain
 *      whose last interval is intervals[i]. Initialize every dp[i] = 1.
 *   4. For each i, look at every earlier j < i. If intervals[j] ends at or
 *      before intervals[i] starts (intervals[j][1] <= intervals[i][0]), then i
 *      can extend j's chain: dp[i] = max(dp[i], dp[j] + 1).
 *   5. Track best = max(dp[i]).
 *   6. The answer is n - best.
 *
 *      import java.util.*;
 *
 *      public class NonOverlappingDP {
 *          public static int eraseOverlapIntervals(int[][] intervals) {
 *              if (intervals.length == 0) return 0;
 *              Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0])); // by start
 *              int n = intervals.length;
 *              int[] dp = new int[n];         // dp[i] = longest chain ending at i
 *              Arrays.fill(dp, 1);
 *              int best = 1;
 *              for (int i = 1; i < n; i++) {
 *                  for (int j = 0; j < i; j++) {
 *                      if (intervals[j][1] <= intervals[i][0]) {   // j ends before i starts
 *                          dp[i] = Math.max(dp[i], dp[j] + 1);
 *                      }
 *                  }
 *                  best = Math.max(best, dp[i]);
 *              }
 *              return n - best;               // remove everything not in the longest chain
 *          }
 *
 *          public static void main(String[] args) {
 *              int[][] intervals = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
 *              System.out.println(eraseOverlapIntervals(intervals)); // 1
 *          }
 *      }
 *
 * The condition intervals[j][1] <= intervals[i][0] encodes the "touching is
 * allowed" rule: j may end exactly where i begins.
 *
 * ------------------------------------------------------------
 * Approach 2: DP + Binary Search
 * ------------------------------------------------------------
 * Algorithm, step by step:
 *   1. If empty, return 0.
 *   2. Sort intervals by END time. Now for any i, all compatible predecessors
 *      form a prefix of the array, because their ends are sorted ascending.
 *   3. Build an ends[] array holding each interval's end, so it can be
 *      binary-searched.
 *   4. dp[i] = best chain length considering the first i+1 intervals (in
 *      end-sorted order). For interval i, binary-search for the rightmost idx
 *      where ends[idx] <= intervals[i][0].
 *   5. Taking i gives 1 + dp[idx] (or just 1 if no predecessor). Skipping i
 *      gives dp[i-1]. Set dp[i] = max(skip, take).
 *   6. Track best, and return n - best.
 *
 *      import java.util.*;
 *
 *      public class NonOverlappingDpBinarySearch {
 *          public static int eraseOverlapIntervals(int[][] intervals) {
 *              if (intervals.length == 0) return 0;
 *              Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1])); // by end
 *              int n = intervals.length;
 *              int[] ends = new int[n];
 *              for (int i = 0; i < n; i++) ends[i] = intervals[i][1];
 *
 *              int[] dp = new int[n];   // dp[i] = best chain among first i+1 intervals
 *              int best = 0;
 *              for (int i = 0; i < n; i++) {
 *                  int idx = latestCompatible(ends, i - 1, intervals[i][0]);
 *                  int take = 1 + (idx >= 0 ? dp[idx] : 0);
 *                  int skip = (i > 0) ? dp[i - 1] : 0;
 *                  dp[i] = Math.max(skip, take);
 *                  best = Math.max(best, dp[i]);
 *              }
 *              return n - best;
 *          }
 *
 *          // rightmost index in [0..hi] whose end <= target, or -1
 *          private static int latestCompatible(int[] ends, int hi, int target) {
 *              int lo = 0, idx = -1;
 *              while (lo <= hi) {
 *                  int mid = (lo + hi) >>> 1;
 *                  if (ends[mid] <= target) { idx = mid; lo = mid + 1; }
 *                  else hi = mid - 1;
 *              }
 *              return idx;
 *          }
 *
 *          public static void main(String[] args) {
 *              int[][] intervals = {{1, 100}, {11, 22}, {1, 11}, {2, 12}};
 *              System.out.println(eraseOverlapIntervals(intervals)); // 2
 *          }
 *      }
 *
 * Because the array is end-sorted, the compatible predecessors are exactly a
 * prefix, which is what makes the binary search valid — ends[] is monotonic
 * non-decreasing.
 *
 * ------------------------------------------------------------
 * Approach 3: Greedy (Sort by End) ✅
 * ------------------------------------------------------------
 * Algorithm, step by step:
 *   1. If empty, return 0.
 *   2. Sort intervals by END time.
 *   3. Keep prevEnd, initialized to -infinity, tracking where the last KEPT
 *      interval ended.
 *   4. Sweep left to right. For each interval [s, e]:
 *        - If s >= prevEnd, it doesn't clash — KEEP it, set prevEnd = e.
 *        - Otherwise it overlaps — REMOVE it, increment the counter, leave
 *          prevEnd unchanged (we keep the earlier-ending one already recorded).
 *   5. Return the removal counter.
 *
 *      import java.util.*;
 *
 *      public class NonOverlappingGreedy {
 *          public static int eraseOverlapIntervals(int[][] intervals) {
 *              if (intervals.length == 0) return 0;
 *              Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1])); // by end
 *              int removed = 0;
 *              int prevEnd = Integer.MIN_VALUE;
 *              for (int[] iv : intervals) {
 *                  if (iv[0] >= prevEnd) {
 *                      prevEnd = iv[1];   // compatible: keep it, advance the frontier
 *                  } else {
 *                      removed++;         // overlaps the kept interval: drop it
 *                  }
 *              }
 *              return removed;
 *          }
 *
 *          public static void main(String[] args) {
 *              int[][] intervals = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
 *              System.out.println(eraseOverlapIntervals(intervals)); // 1
 *          }
 *      }
 *
 * When an overlap is found, we always discard the CURRENT interval rather than
 * the one already kept — and since we iterate in end-sorted order, the kept
 * interval always has the smaller (or equal) end, so it's the better one to
 * retain. That single fact is the whole correctness argument.
 *
 * ============================================================
 * 5. TIME & SPACE COMPLEXITY
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1: DP (Longest Chain)
 * ------------------------------------------------------------
 * Time — O(n^2). Sorting is O(n log n). The double loop runs sum(i) =
 *   n(n-1)/2 iterations, each O(1), giving O(n^2), which dominates.
 * Space — O(n). The dp array holds n integers.
 * Numeric feel: at n = 1,000 the inner work is ~500,000 comparisons — instant.
 *   At n = 100,000 it's ~5 x 10^9 operations — seconds to minutes, too slow.
 *
 * ------------------------------------------------------------
 * Approach 2: DP + Binary Search
 * ------------------------------------------------------------
 * Time — O(n log n). Sort is O(n log n). The loop runs n times, each doing one
 *   O(log n) binary search: O(n log n) total.
 * Space — O(n). The dp array and the ends array each hold n integers.
 * Numeric feel: at n = 100,000, log2 n ~ 17, so ~1.7 x 10^6 search steps plus
 *   the sort — milliseconds.
 *
 * ------------------------------------------------------------
 * Approach 3: Greedy ✅
 * ------------------------------------------------------------
 * Time — O(n log n). Sort dominates; the single sweep is O(n).
 * Space — O(1). Only two scalars (removed, prevEnd) beyond the sort overhead.
 * Numeric feel: at n = 100,000, the sweep is 100,000 constant-time steps and
 *   the sort ~1.7 x 10^6 comparisons — the fastest and leanest of the three.
 *
 * ============================================================
 * 6. COMPLEXITY COMPARISON GRAPH
 * ============================================================
 * TIME — Size of input data (n)  vs  Time to complete
 * time |                                ╱ DP-quadratic  O(n^2)             Bad
 *      |                              ╱
 *      |                            ╱
 *      |                          ╱
 *      |                        ╱
 *      |                     ╱
 *      |                  ╱        ___ DP+binary search  O(n log n)  Fair
 *      |               ╱     __╱‾‾‾
 *      |            ╱ __╱‾‾‾
 *      |        ╱_ ╱‾‾        ______ Greedy  O(n log n)  Fair  ✅ optimal
 *      |    ╱_╱‾ __╱‾‾‾‾
 *      |╱_╱‾_╱‾‾
 *      └──────────────────────────────────────► n
 *        small                          large
 *
 * SPACE — Size of input data (n)  vs  Memory used
 *  mem |                                    ___ DP-quadratic     O(n)  Good
 *      |                              ___╱‾‾
 *      |                        ___╱‾‾      ___ DP+binary search O(n)  Good
 *      |                  ___╱‾‾  ___╱‾‾
 *      |            ___╱‾‾ __╱‾‾
 *      |      ___╱‾__╱‾‾
 *      |  ___╱_╱‾
 *      |╱_╱‾  ______________________________ Greedy  O(1)  Excellent  ✅ optimal
 *      └──────────────────────────────────────► n
 *        small                          large
 *
 * Greedy and DP+binary search tie for the fastest time (O(n log n), so greedy
 * carries the ✅ optimal tag on time), while greedy alone sits flat at O(1)
 * memory and is ✅ optimal on space — it dominates both DP variants with no
 * trade-off to make.
 *
 * ============================================================
 * 7. COMPLETE WORKED EXAMPLES
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1 — DP, on [[1,2],[2,3],[3,4],[1,3]]
 * ------------------------------------------------------------
 * After sorting by start: [1,2], [1,3], [2,3], [3,4] (indices 0..3).
 * | i | interval | check against j | dp[i] |
 * |---|----------|-----------------|-------|
 * | 0 | [1,2]    | —               | 1 |
 * | 1 | [1,3]    | j=0: end 2 > start 1, no | 1 |
 * | 2 | [2,3]    | j=0: end 2 <= start 2 ✓ dp=2; j=1: end 3 > 2, no | 2 |
 * | 3 | [3,4]    | j=0: 2<=3 ✓ dp=2; j=1: 3<=3 ✓ dp=2; j=2: 3<=3 ✓ dp=3 | 3 |
 * best = 3, n = 4 → answer 4 - 3 = 1. ✔
 *
 * ------------------------------------------------------------
 * Approach 2 — DP + Binary Search, on [[1,100],[11,22],[1,11],[2,12]]
 * ------------------------------------------------------------
 * Sorted by end: [1,11](e11), [2,12](e12), [11,22](e22), [1,100](e100).
 * ends = [11,12,22,100].
 * | i | interval | search end <= start | idx | take | skip | dp[i] |
 * |---|----------|---------------------|-----|------|------|-------|
 * | 0 | [1,11]   | end <= 1? none      | -1  | 1    | 0    | 1 |
 * | 1 | [2,12]   | end <= 2? none      | -1  | 1    | 1    | 1 |
 * | 2 | [11,22]  | end <= 11? ends[0]=11 ✓ | 0 | 1+dp[0]=2 | 1 | 2 |
 * | 3 | [1,100]  | end <= 1? none      | -1  | 1    | 2    | 2 |
 * best = 2, n = 4 → answer 4 - 2 = 2. ✔
 *
 * ------------------------------------------------------------
 * Approach 3 — Greedy, on [[1,2],[2,3],[3,4],[1,3]]
 * ------------------------------------------------------------
 * Sorted by end: [1,2], [1,3], [2,3], [3,4]. Start prevEnd = -inf, removed = 0.
 * | step | interval | start >= prevEnd? | action | prevEnd | removed |
 * |------|----------|-------------------|--------|---------|---------|
 * | 1    | [1,2]    | 1 >= -inf ✓       | keep   | 2       | 0 |
 * | 2    | [1,3]    | 1 >= 2 ✗          | remove | 2       | 1 |
 * | 3    | [2,3]    | 2 >= 2 ✓          | keep   | 3       | 1 |
 * | 4    | [3,4]    | 3 >= 3 ✓          | keep   | 4       | 1 |
 * Answer: 1. ✔ At step 2 we drop [1,3] (end 3) and keep [1,2] (end 2) — the
 * earlier-ending interval, exactly as the greedy rule dictates.
 *
 * ============================================================
 * 8. EDGE CASES
 * ============================================================
 * | Edge Case               | Input | Expected Output | How Handled |
 * |-------------------------|-------|-----------------|-------------|
 * | Single interval         | [[1,2]] | 0 | Loop keeps it, prevEnd set once, nothing removed |
 * | Already non-overlapping | [[1,2],[2,3]] | 0 | Touching allowed (start >= prevEnd), both kept |
 * | All identical           | [[1,2],[1,2],[1,2]] | 2 | First kept, other two fail start >= prevEnd, both counted |
 * | Full containment        | [[1,100],[2,3],[3,4]] | 1 | End-sort puts [2,3],[3,4] first; [1,100] starts 1 < prevEnd → removed |
 * | Touching at boundary    | [[1,2],[2,3],[3,4]] | 0 | start == prevEnd passes the >= test, all kept |
 * | Max-size input          | n = 10^5 intervals | count | O(n log n) greedy stays within limits; O(n^2) DP would time out |
 * | Negative coordinates    | [[-5,-2],[-3,0]] | 1 | Signed-int comparisons work; prevEnd = Integer.MIN_VALUE is safely below all starts |
 *
 * ============================================================
 * 9. APPROACH RISK MITIGATION
 * ============================================================
 * | Approach            | Risk | Mitigation |
 * |---------------------|------|------------|
 * | DP (longest chain)  | O(n^2) times out at n = 10^5 | Use only for small inputs or teaching; switch to greedy for real constraints |
 * | DP + binary search  | Off-by-one in the search boundary (< vs <=, wrong hi) drops or double-counts predecessors | Search for rightmost end <= start; test on touching cases like [1,2],[2,3] |
 * | Greedy (sort by end)| Sorting by start instead of end, or > instead of >=, yields wrong answers | Always sort by end; use start >= prevEnd; seed prevEnd = Integer.MIN_VALUE |
 *
 * ============================================================
 * 10. FINAL SUMMARY
 * ============================================================
 * | Approach            | Time | Space | Code Complexity | Recommended? |
 * |---------------------|------|-------|-----------------|--------------|
 * | DP (longest chain)  | O(n^2) | O(n) | Low | ❌ too slow at max n; teaching only |
 * | DP + binary search  | O(n log n) | O(n) | High | ✅ acceptable; correct and fast but more code and O(n) memory |
 * | Greedy (sort by end)| O(n log n) | O(1) | Low | ✅✅ best — optimal on both time and space, few lines |
 *
 * Recommended Approach: The greedy sort-by-end sweep — optimal on time AND
 * space with no trade-off, and the shortest to write correctly.
 *
 * What to Remember: This is activity selection wearing a disguise — reframe
 * "minimum removals" as "maximum non-overlapping kept," then greedily keep the
 * interval that ENDS EARLIEST whenever it doesn't clash with the last kept one.
 * Sort by END, compare with start >= prevEnd so touching endpoints count as
 * compatible, and count everything you skip.
 */
// @formatter:on
