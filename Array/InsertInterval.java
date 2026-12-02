package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InsertInterval {
    public static void main(String[] args) {
        InsertInterval insertInterval = new InsertInterval();
        System.out.println("InsertInterval : "
                + Arrays.deepToString(
                        insertInterval.insertSortMerge(new int[][] { { 1, 3 }, { 6, 9 } }, new int[] { 2, 5 })));
        System.out.println("InsertInterval : " + Arrays.deepToString(insertInterval.insertSortMerge(
                new int[][] { { 1, 2 }, { 3, 5 }, { 6, 7 }, { 8, 10 }, { 12, 16 } }, new int[] { 4, 8 })));
        System.out.println("-----------------------");
        System.out.println("InsertInterval : "
                + Arrays.deepToString(
                        insertInterval.insertBinarySearch(new int[][] { { 1, 3 }, { 6, 9 } }, new int[] { 2, 5 })));
        System.out.println("InsertInterval : " + Arrays.deepToString(insertInterval.insertBinarySearch(
                new int[][] { { 1, 2 }, { 3, 5 }, { 6, 7 }, { 8, 10 }, { 12, 16 } }, new int[] { 4, 8 })));
        System.out.println("-----------------------");
        System.out.println("InsertInterval : "
                + Arrays.deepToString(
                        insertInterval.insertLinearScan(new int[][] { { 1, 3 }, { 6, 9 } }, new int[] { 2, 5 })));
        System.out.println("InsertInterval : " + Arrays.deepToString(insertInterval.insertLinearScan(
                new int[][] { { 1, 2 }, { 3, 5 }, { 6, 7 }, { 8, 10 }, { 12, 16 } }, new int[] { 4, 8 })));
    }

    // @formatter:off
    /*
     * https://leetcode.com/problems/insert-interval/description/
     * 
     * You are given an array of non-overlapping intervals intervals where
     * intervals[i] = [starti, endi] represent the start and the end of the ith
     * interval and intervals is sorted in ascending order by starti. You are also
     * given an interval newInterval = [start, end] that represents the start and
     * end of another interval.
     * 
     * Two intervals are considered overlapping if they share at least one point.
     * 
     * Insert newInterval into intervals such that intervals is still sorted in
     * ascending order by starti and intervals still does not have any overlapping
     * intervals (merge overlapping intervals if necessary).
     * 
     * Return intervals after the insertion.
     * 
     * Note that you don't need to modify intervals in-place. You can make a new
     * array and return it.
     * 
     * 
     * 
     * Example 1:
     * 
     * Input:
     * int[][] intervals = new int[][]{{1, 3}, {6, 9}};
     * int[] newInterval = new int[]{2, 5};
     * 
     * Output: [[1,5],[6,9]]
     * Example 2:
     * 
     * Input:
     * int[][] intervals = new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
     * int[] newInterval = new int[]{4, 8};
     * 
     * Output: [[1,2],[3,10],[12,16]]
     * Explanation: Because the new interval [4,8] overlaps with [3,5],[6,7],[8,10].
     * 
     * 
     * Constraints:
     * 
     * 0 <= intervals.length <= 104
     * intervals[i].length == 2
     * 0 <= starti <= endi <= 105
     * intervals is sorted by starti in ascending order.
     * newInterval.length == 2
     * 0 <= start <= end <= 105
     */
    // @formatter:on

    // @formatter:off
    /**
     * 
     * | Approach     | Time       | Space | Code | Recommended?                          |
     * |--------------|------------|-------|------|---------------------------------------|
     * | Sort + Merge | O(n log n) | O(n)  | Low  | ❌ wastes the sorted-input guarantee  |
     * 
     * @param intervals
     * @param newInterval
     * @return
     */
    // @formatter:on
    public int[][] insertSortMerge(int[][] intervals, int[] newInterval) {
        List<int[]> all = new ArrayList<>(Arrays.asList(intervals));
        all.add(newInterval);
        all.sort((a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] iv : all) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < iv[0]) {
                merged.add(new int[] { iv[0], iv[1] });
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], iv[1]);
            }
        }
        return merged.toArray(new int[0][]);
    }

    // @formatter:off
    /**
     * 
     * | Approach     | Time       | Space | Code | Recommended?                          |
     * |--------------|------------|-------|------|---------------------------------------|
     * | Binary Search| O(n)       | O(1)  | High | ✅ acceptable - same asymptotics as   |
     * |              |            |       |      | linear, more code, only if required   |
     * 
     * @param intervals
     * @param newInterval
     * @return
     */
    // @formatter:on
    public int[][] insertBinarySearch(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        int lo = firstEndAtLeast(intervals, newInterval[0]);
        int hi = firstStartGreater(intervals, newInterval[1]);

        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < lo; i++)
            res.add(intervals[i]);
        if (lo < hi) {
            int s = Math.min(newInterval[0], intervals[lo][0]);
            int e = Math.max(newInterval[1], intervals[hi - 1][1]);
            res.add(new int[] { s, e });
        } else {
            res.add(new int[] { newInterval[0], newInterval[1] });
        }

        for (int i = hi; i < n; i++)
            res.add(intervals[i]);

        return res.toArray(new int[0][]);
    }

    private int firstEndAtLeast(int[][] a, int target) {
        int lo = 0, hi = a.length;
        while (lo < hi) {
            int m = (lo + hi) >>> 1;
            if (a[m][1] < target)
                lo = m + 1;
            else
                hi = m;
        }
        return lo;
    }

    private int firstStartGreater(int[][] a, int target) {
        int lo = 0, hi = a.length;
        while (lo < hi) {
            int m = (lo + hi) >>> 1;
            if (a[m][0] <= target)
                lo = m + 1;
            else
                hi = m;
        }
        return lo;
    }

    // @formatter:off
    /**
     * 
     * | Approach     | Time       | Space | Code | Recommended?                          |
     * |--------------|------------|-------|------|---------------------------------------|
     * | Linear Scan  | O(n)       | O(1)  | Low  | ✅✅ best - time & space optimal,      |
     * |              |            |       |      | simplest to get right                 |
     * 
     * @param intervals
     * @param newInterval
     * @return
     */
    // @formatter:on
    public int[][] insertLinearScan(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        int i = 0, n = intervals.length;
        while (i < n && intervals[i][1] < newInterval[0]) {
            res.add(intervals[i]);
            i++;
        }

        int s = newInterval[0], e = newInterval[1];
        while (i < n && intervals[i][0] <= e) {
            s = Math.min(s, intervals[i][0]);
            e = Math.max(e, intervals[i][1]);
            i++;
        }

        res.add(new int[] { s, e });
        while (i < n) {
            res.add(intervals[i]);
            i++;
        }
        return res.toArray(new int[0][]);
    }
}

// @formatter:off
/*
 * ============================================================
 * INSERT INTERVAL - DEEP DIVE EXPLANATION
 * ============================================================
 * LeetCode 57. Insert Interval | Difficulty: Medium
 *
 * ============================================================
 * 1. PROBLEM STATEMENT
 * ============================================================
 * ------------------------------------------------------------
 * What is the Problem?
 * ------------------------------------------------------------
 * You are given a list of intervals that are already sorted by
 * their start value and are mutually non-overlapping. You are
 * also given one new interval. Insert the new interval so the
 * list stays sorted and non-overlapping, merging the new
 * interval with any existing intervals it overlaps or touches.
 *
 * This is the natural sequel to LeetCode 56 (Merge Intervals),
 * but the input is already sorted and clean, and only one new
 * interval disturbs that order.
 *
 * ------------------------------------------------------------
 * Input Format
 * ------------------------------------------------------------
 *  - int[][] intervals : n intervals int[]{start, end}, sorted
 *    ascending by start, non-overlapping.
 *  - int[] newInterval : a single interval int[]{start, end}.
 *
 * ------------------------------------------------------------
 * Output Format
 * ------------------------------------------------------------
 *  - int[][] : resulting intervals after insertion + merge,
 *    still sorted by start and still non-overlapping.
 *
 * ------------------------------------------------------------
 * Constraints
 * ------------------------------------------------------------
 *  - 0 <= n <= 10^4
 *  - intervals[i].length == newInterval.length == 2
 *  - 0 <= start_i <= end_i <= 10^5
 *  - intervals is sorted by start_i ascending.
 *  - Input intervals do not overlap each other.
 *
 * ------------------------------------------------------------
 * What Exactly Needs to Be Computed?
 * ------------------------------------------------------------
 * The minimal set of non-overlapping intervals covering exactly
 * the union of all original intervals plus the new interval.
 * Two intervals that merely touch at a point (e.g. [1,2] and
 * [2,5]) count as overlapping and must be merged.
 *
 * ------------------------------------------------------------
 * Quick Example
 * ------------------------------------------------------------
 *   intervals   = [[1,3],[6,9]]
 *   newInterval = [2,5]
 *   output      = [[1,5],[6,9]]   // [1,3] and [2,5] -> [1,5]
 *
 * ============================================================
 * 2. INTUITION
 * ============================================================
 * ------------------------------------------------------------
 * Core Idea in Simple Terms
 * ------------------------------------------------------------
 * Because the list is already sorted and clean, the new
 * interval can only cause trouble in ONE contiguous stretch of
 * the list. Everything strictly left of that stretch is
 * untouched, everything strictly right is untouched, and the
 * middle stretch collapses (with the new interval) into a
 * single merged interval. The answer is three pieces glued
 * together: left-as-is + one merged block + right-as-is.
 *
 * ------------------------------------------------------------
 * How a Human Reasons About It
 * ------------------------------------------------------------
 * Intervals are booked meeting rooms on a sorted timeline, none
 * touching. You want to book a new meeting [s, e]:
 *   1. Walk left to right. Any meeting that ends before yours
 *      starts is irrelevant - copy it to the answer.
 *   2. On reaching a meeting that starts at or before your end,
 *      you are in the overlap zone. Keep swallowing meetings,
 *      stretching your start down and end up, as long as the
 *      next meeting starts within your (growing) end.
 *   3. When the next meeting starts strictly after your end, the
 *      overlap zone is over. Drop your one merged booking in.
 *   4. Copy every remaining meeting to the answer.
 *
 * ------------------------------------------------------------
 * What Makes This Tricky?
 * ------------------------------------------------------------
 * | Challenge              | Why it's tricky                   |
 * |------------------------|-----------------------------------|
 * | Touching endpoints     | [1,2] and [2,5] share only point  |
 * |                        | 2, but that counts as overlap ->  |
 * |                        | use <=/>=, not strict </>.        |
 * | Merge expands as you go| Merging raises the running end,   |
 * |                        | which can pull in a further       |
 * |                        | interval; re-check vs updated end.|
 * | New before/after all   | If it overlaps nothing it must    |
 * |                        | still land in sorted position.    |
 * | Empty input            | n = 0 -> answer is [newInterval]; |
 * |                        | every loop must be empty-safe.    |
 * | Growing both ends      | merged start = min(new.start,     |
 * |                        | first.start); forgetting min loses|
 * |                        | coverage when existing starts     |
 * |                        | earlier than the new interval.    |
 *
 * ============================================================
 * 3. APPROACH OVERVIEW
 * ============================================================
 * | # | Approach        | Key Idea                  | Best Used When            | Time       | Space(aux) |
 * |---|-----------------|---------------------------|---------------------------|------------|------------|
 * | 1 | Sort + Merge    | Append new, sort all,     | You ignore the sorted     | O(n log n) | O(n)       |
 * |   | (brute force)   | sweep-merge (LC 56 style) | gift / reuse merge code   |            |            |
 * | 2 | Binary Search   | Binary-search first/last  | You want fewest compares  | O(n)       | O(1) ✅    |
 * |   | boundaries      | overlapping, splice       | to locate the window      |            |            |
 * | 3 | Linear Scan     | One pass: before / merge  | Default for this sorted,  | O(n) ✅    | O(1) ✅    |
 * |   | (three-phase)   | run / after               | non-overlapping input     |            |            |
 *
 * Space is auxiliary space, excluding the O(n) output array
 * every approach must build.
 *
 * Trade-off: Approach 1 throws away that the input is sorted,
 * paying O(n log n) for a job the structure allows in O(n).
 * Approaches 2 and 3 are both time-optimal at O(n) - you cannot
 * beat O(n) because the output alone may hold n+1 intervals to
 * write. Approach 3 is the clean optimal: simplest to write
 * correctly, and its single pass already visits every interval,
 * so the binary search in Approach 2 saves only comparison work
 * while locating the window, not the dominant O(n) copy cost.
 * Prefer Approach 3; reach for Approach 2 only when the "can you
 * use binary search here?" follow-up is explicitly asked.
 *
 * ============================================================
 * 4. DETAILED SOLUTIONS IN JAVA
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1: Sort + Merge (Brute Force)
 * ------------------------------------------------------------
 * Algorithm:
 *   1. Copy all existing intervals into a list, add newInterval.
 *   2. Sort the list ascending by start.
 *   3. Sweep once: if an interval starts after the last kept
 *      end, append it; else extend the last kept end to the max.
 *   4. Return the swept list.
 *
 *    import java.util.*;
 *
 *    public class InsertIntervalSortMerge {
 *        public int[][] insert(int[][] intervals, int[] newInterval) {
 *            List<int[]> all = new ArrayList<>(Arrays.asList(intervals));
 *            all.add(newInterval);
 *            all.sort((a, b) -> Integer.compare(a[0], b[0]));
 *
 *            List<int[]> merged = new ArrayList<>();
 *            for (int[] iv : all) {
 *                if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < iv[0]) {
 *                    merged.add(new int[]{iv[0], iv[1]});      // no overlap -> new block
 *                } else {
 *                    int[] last = merged.get(merged.size() - 1);
 *                    last[1] = Math.max(last[1], iv[1]);       // overlap -> stretch end
 *                }
 *            }
 *            return merged.toArray(new int[0][]);
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] intervals = {{1, 3}, {6, 9}};
 *            int[] newInterval = {2, 5};
 *            System.out.println(Arrays.deepToString(
 *                new InsertIntervalSortMerge().insert(intervals, newInterval)));
 *            // [[1, 5], [6, 9]]
 *        }
 *    }
 *
 * The merge test is last.end < iv.start to OPEN a new block, so
 * equal endpoints (last.end == iv.start) fall into else and
 * merge - matching the touch-merges rule.
 *
 * ------------------------------------------------------------
 * Approach 2: Binary Search Boundaries
 * ------------------------------------------------------------
 * Algorithm:
 *   1. lo = first index i with intervals[i].end >= new.start.
 *      Everything before lo ends too early to touch.
 *   2. hi = first index i with intervals[i].start > new.end.
 *      Everything from hi on starts too late to touch.
 *   3. Copy intervals[0 .. lo-1] verbatim.
 *   4. If lo < hi, intervals [lo, hi) all touch; merge into one
 *      block start = min(new.start, intervals[lo].start),
 *      end = max(new.end, intervals[hi-1].end). Else (lo == hi)
 *      insert newInterval alone.
 *   5. Copy intervals[hi .. n-1] verbatim.
 *
 *    import java.util.*;
 *
 *    public class InsertIntervalBinary {
 *        public int[][] insert(int[][] intervals, int[] newInterval) {
 *            int n = intervals.length;
 *            int lo = firstEndAtLeast(intervals, newInterval[0]);   // first that can overlap
 *            int hi = firstStartGreater(intervals, newInterval[1]); // first strictly after
 *
 *            List<int[]> res = new ArrayList<>();
 *            for (int i = 0; i < lo; i++) res.add(intervals[i]);
 *
 *            if (lo < hi) {                                          // an overlap run exists
 *                int s = Math.min(newInterval[0], intervals[lo][0]);
 *                int e = Math.max(newInterval[1], intervals[hi - 1][1]);
 *                res.add(new int[]{s, e});
 *            } else {                                                // no overlap at all
 *                res.add(new int[]{newInterval[0], newInterval[1]});
 *            }
 *
 *            for (int i = hi; i < n; i++) res.add(intervals[i]);
 *            return res.toArray(new int[0][]);
 *        }
 *
 *        // first index i with intervals[i][1] >= target  (else n)
 *        private int firstEndAtLeast(int[][] a, int target) {
 *            int lo = 0, hi = a.length;
 *            while (lo < hi) {
 *                int m = (lo + hi) >>> 1;
 *                if (a[m][1] < target) lo = m + 1; else hi = m;
 *            }
 *            return lo;
 *        }
 *
 *        // first index i with intervals[i][0] > target  (else n)
 *        private int firstStartGreater(int[][] a, int target) {
 *            int lo = 0, hi = a.length;
 *            while (lo < hi) {
 *                int m = (lo + hi) >>> 1;
 *                if (a[m][0] <= target) lo = m + 1; else hi = m;
 *            }
 *            return lo;
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] intervals = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
 *            int[] newInterval = {4, 8};
 *            System.out.println(Arrays.deepToString(
 *                new InsertIntervalBinary().insert(intervals, newInterval)));
 *            // [[1, 2], [3, 10], [12, 16]]
 *        }
 *    }
 *
 * firstEndAtLeast uses >= and firstStartGreater uses >; that
 * asymmetry makes touching endpoints count as overlap. The
 * copies in steps 3 and 5 are still O(n), so binary search trims
 * comparisons, not the dominant cost.
 *
 * ------------------------------------------------------------
 * Approach 3: Linear Scan - Three-Phase (Optimal)
 * ------------------------------------------------------------
 * Algorithm:
 *   1. Phase A (before): while intervals[i].end < new.start,
 *      copy it and advance.
 *   2. Phase B (merge): s = new.start, e = new.end. While
 *      intervals[i].start <= e, fold in: s = min(s, .start),
 *      e = max(e, .end), advance. Then append [s, e] once.
 *   3. Phase C (after): copy every remaining interval verbatim.
 *
 *    import java.util.*;
 *
 *    public class InsertIntervalLinear {
 *        public int[][] insert(int[][] intervals, int[] newInterval) {
 *            List<int[]> res = new ArrayList<>();
 *            int i = 0, n = intervals.length;
 *
 *            // Phase A: intervals ending before the new one begins
 *            while (i < n && intervals[i][1] < newInterval[0]) {
 *                res.add(intervals[i]);
 *                i++;
 *            }
 *
 *            // Phase B: absorb every interval overlapping/touching the growing new one
 *            int s = newInterval[0], e = newInterval[1];
 *            while (i < n && intervals[i][0] <= e) {
 *                s = Math.min(s, intervals[i][0]);
 *                e = Math.max(e, intervals[i][1]);
 *                i++;
 *            }
 *            res.add(new int[]{s, e});
 *
 *            // Phase C: the rest, untouched
 *            while (i < n) {
 *                res.add(intervals[i]);
 *                i++;
 *            }
 *            return res.toArray(new int[0][]);
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] intervals = {{1, 3}, {6, 9}};
 *            int[] newInterval = {2, 5};
 *            System.out.println(Arrays.deepToString(
 *                new InsertIntervalLinear().insert(intervals, newInterval)));
 *            // [[1, 5], [6, 9]]
 *        }
 *    }
 *
 * Key subtlety: Phase B compares against e, the RUNNING merged
 * end, not the original new.end. That lets a merge chain-react:
 * swallowing [3,5] may raise e to 5, letting [4,8] in, raising
 * e to 8, and so on.
 *
 * ============================================================
 * 5. TIME & SPACE COMPLEXITY
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1 - Sort + Merge
 * ------------------------------------------------------------
 * Time : build list O(n) + sort n+1 intervals O(n log n) +
 *        sweep O(n) = O(n log n), dominated by the sort.
 * Space: O(n) combined list + O(n) output; sort uses O(n).
 *        Auxiliary O(n).
 * Numbers: n = 10^4 -> sort ~ 10^4 * log2(10^4) ~ 1.3 x 10^5
 *        comparisons.
 *
 * ------------------------------------------------------------
 * Approach 2 - Binary Search
 * ------------------------------------------------------------
 * Time : two binary searches 2*log2(n) = O(log n); prefix +
 *        suffix copy O(n). Total O(n) - copies dominate.
 * Space: O(1) auxiliary (a few indices) beyond O(n) output.
 * Numbers: n = 10^4 -> locate ~ 2*log2(10^4) ~ 27 comparisons,
 *        then up to 10^4 copy operations.
 *
 * ------------------------------------------------------------
 * Approach 3 - Linear Scan
 * ------------------------------------------------------------
 * Time : each interval examined once across three phases -> O(n).
 * Space: O(1) auxiliary (indices + accumulators s, e) beyond
 *        O(n) output.
 * Numbers: n = 10^4 -> ~10^4 visits, constant work each; roughly
 *        10^4 - 2x10^4 primitive operations.
 *
 * ============================================================
 * 6. COMPLEXITY COMPARISON GRAPH
 * ============================================================
 * TIME - Size of input data (n)  vs  Time to complete
 * time |                               /~ Sort+Merge  O(n log n)   Fair
 *      |                          __/~~
 *      |                    __ /~~
 *      |               _ /~~        ______ Binary Search  O(n)  Good
 *      |          _ /~ _____/~~~~~~
 *      |      _ /_/~~~~______________ Linear Scan  O(n)  Good  ✅ optimal
 *      |   _/_/~~~~~
 *      | //~
 *      +--------------------------------------► n
 *        small                          large
 *
 * SPACE - Size of input data (n)  vs  Memory used  (aux, output excluded)
 *  mem |                                 /~ Sort+Merge  O(n)  Good
 *      |                            __/~~
 *      |                       _ /~~
 *      |                 _ _/~~
 *      |           _ /~~
 *      |      _ /~~
 *      |/_______________________________ Linear / Binary  O(1)  Excellent  ✅ optimal
 *      +--------------------------------------► n
 *        small                          large
 *
 * On time, Linear Scan and Binary Search tie at O(n) (the output
 * copy is unavoidable, so O(n) is the floor - Linear is marked
 * optimal as the simplest), while Sort+Merge is Fair at
 * O(n log n); on space, Linear and Binary share the optimal O(1)
 * auxiliary footprint whereas Sort+Merge needs an extra O(n)
 * list - so Linear Scan wins on both axes at once.
 *
 * ============================================================
 * 7. COMPLETE WORKED EXAMPLES
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1 - Sort + Merge
 * ------------------------------------------------------------
 * intervals = [[1,3],[6,9]], newInterval = [2,5]
 *   After append: [[1,3],[6,9],[2,5]]
 *   After sort  : [[1,3],[2,5],[6,9]]
 *   Sweep:
 *     [1,3] -> merged empty -> add.  merged = [[1,3]]
 *     [2,5] -> last end 3 NOT < 2 -> overlap -> end=max(3,5)=5.
 *              merged = [[1,5]]
 *     [6,9] -> last end 5 < 6 -> new block. merged=[[1,5],[6,9]]
 *   Output: [[1,5],[6,9]]
 *
 * ------------------------------------------------------------
 * Approach 2 - Binary Search
 * ------------------------------------------------------------
 * intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], new = [4,8]
 * | Step        | Computation                        | Result  |
 * |-------------|------------------------------------|---------|
 * | lo=firstEnd | first end >= 4: ends 2,5,7,10,16   | lo = 1  |
 * | AtLeast(4)  | -> 5 at index 1                    |         |
 * | hi=firstSt  | first start > 8: starts 1,3,6,8,12 | hi = 4  |
 * | Greater(8)  | -> 12 at index 4                   |         |
 * | prefix      | copy intervals[0..0]               | [[1,2]] |
 * | merge block | lo(1)<hi(4): s=min(4,3)=3,         | [3,10]  |
 * |             | e=max(8,10)=10                     |         |
 * | suffix      | copy intervals[4..4]               | [[12,16]]|
 * Output: [[1,2],[3,10],[12,16]]
 *
 * ------------------------------------------------------------
 * Approach 3 - Linear Scan
 * ------------------------------------------------------------
 * intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], new = [4,8]
 *   Phase A (end < 4?):
 *     [1,2] end 2 < 4 -> copy, i=1. [3,5] end 5<4? no -> stop.
 *     res = [[1,2]]
 *   Phase B (start <= e; s=4, e=8):
 *     [3,5]  start 3<=8 -> s=min(4,3)=3, e=max(8,5)=8,  i=2
 *     [6,7]  start 6<=8 -> s=3,          e=max(8,7)=8,  i=3
 *     [8,10] start 8<=8 -> s=3,          e=max(8,10)=10,i=4
 *     [12,16]start 12<=10? no -> stop. append [3,10].
 *     res = [[1,2],[3,10]]
 *   Phase C: [12,16] -> copy. res = [[1,2],[3,10],[12,16]]
 *   Output: [[1,2],[3,10],[12,16]]
 *
 * ============================================================
 * 8. EDGE CASES
 * ============================================================
 * | Edge Case            | Input                        | Expected           | How Handled                         |
 * |----------------------|------------------------------|--------------------|-------------------------------------|
 * | Empty interval list  | []  , new=[5,7]              | [[5,7]]            | Loops guard i<n; Phase B appends.   |
 * | New before all       | [[3,5],[7,9]], new=[1,2]     | [[1,2],[3,5],[7,9]]| A copies none, B appends [1,2].     |
 * | New after all        | [[3,5],[7,9]], new=[10,12]   | [[3,5],[7,9],[10,12]]| A copies all, B appends [10,12].  |
 * | Fully contained      | [[1,5]], new=[2,3]           | [[1,5]]            | B: s=min(2,1)=1, e=max(3,5)=5.      |
 * | Only touching        | [[1,2],[3,4],[5,6]], new=[2,5]| [[1,6]]           | <=/>= treat shared points as overlap.|
 * | New swallows all     | [[2,3],[5,7]], new=[1,10]    | [[1,10]]           | B keeps extending e to 10.          |
 * | Zero-width point     | [[1,5]], new=[0,0]           | [[0,0],[1,5]]      | 5<0? no; 1<=0? no -> [0,0] inserted.|
 *
 * ============================================================
 * 9. APPROACH RISK MITIGATION
 * ============================================================
 * | Approach      | Risk                              | Mitigation                                  |
 * |---------------|-----------------------------------|---------------------------------------------|
 * | Sort + Merge  | Discards sorted input, O(n log n);| Use only as fallback; sort strictly by      |
 * |               | comparator bug on equal starts    | start and let the sweep handle ties.        |
 * | Binary Search | Off-by-one bounds (>= vs >); think| Write both as textbook lower_bound; test    |
 * |               | copies make it sub-linear         | lo==hi and touch-only; don't claim <O(n).   |
 * | Linear Scan   | Comparing Phase B to original end;| Fold with s=min, e=max and loop on          |
 * |               | dropping the min on the start     | intervals[i][0] <= e using the updated e.   |
 *
 * ============================================================
 * 10. FINAL SUMMARY
 * ============================================================
 * | Approach     | Time       | Space | Code | Recommended?                          |
 * |--------------|------------|-------|------|---------------------------------------|
 * | Sort + Merge | O(n log n) | O(n)  | Low  | ❌ wastes the sorted-input guarantee  |
 * | Binary Search| O(n)       | O(1)  | High | ✅ acceptable - same asymptotics as   |
 * |              |            |       |      | linear, more code, only if required   |
 * | Linear Scan  | O(n)       | O(1)  | Low  | ✅✅ best - time & space optimal,      |
 * |              |            |       |      | simplest to get right                 |
 *
 * Recommended Approach: the Linear Scan (three-phase) - O(n)
 * time and O(1) auxiliary space, tying the theoretical floor on
 * both axes while staying easiest to implement correctly.
 *
 * What to Remember: when input intervals are pre-sorted and
 * non-overlapping, inserting one interval is a three-phase
 * single pass - copy everything before, merge the one contiguous
 * overlap run into a single [min-start, max-end] block, copy
 * everything after. The whole trick lives in the merge loop
 * condition: compare the next interval's start against the
 * RUNNING merged end (with <= so touching counts), and always
 * take min on the start and max on the end.
 */
// @formatter:on
