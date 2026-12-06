package Array;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class MergeIntervals {
    public static void main(String[] args) {
        MergeIntervals mergeIntervals = new MergeIntervals();
        System.out.println("MergeIntervals : "
                + mergeIntervals.mergeGraphComponents(new int[][] { { 1, 3 }, { 2, 6 }, { 8, 10 }, { 15, 18 } }));// [[1,6],[8,10],[15,18]]
        System.out
                .println("MergeIntervals : " + mergeIntervals.mergeGraphComponents(new int[][] { { 1, 4 }, { 4, 5 } }));// [[1,5]]
        System.out
                .println("MergeIntervals : " + mergeIntervals.mergeGraphComponents(new int[][] { { 4, 7 }, { 1, 4 } }));// [[1,7]]
        System.out.println("-------------------------");
        System.out.println("MergeIntervals : "
                + Arrays.deepToString(mergeIntervals
                        .mergeSortLinearSweep(new int[][] { { 1, 3 }, { 2, 6 }, { 8, 10 }, { 15, 18 } })));// [[1,6],[8,10],[15,18]]
        System.out
                .println("MergeIntervals : " + Arrays.deepToString(mergeIntervals
                        .mergeSortLinearSweep(new int[][] { { 1, 4 }, { 4, 5 } })));// [[1,5]]
        System.out
                .println("MergeIntervals : " + Arrays.deepToString(mergeIntervals
                        .mergeSortLinearSweep(new int[][] { { 4, 7 }, { 1, 4 } })));// [[1,7]]
        System.out.println("-------------------------");
        System.out.println("MergeIntervals : "
                + Arrays.deepToString(mergeIntervals
                        .mergeSweepLine(new int[][] { { 1, 3 }, { 2, 6 }, { 8, 10 }, { 15, 18 } })));// [[1,6],[8,10],[15,18]]
        System.out
                .println("MergeIntervals : " + Arrays.deepToString(mergeIntervals
                        .mergeSweepLine(new int[][] { { 1, 4 }, { 4, 5 } })));// [[1,5]]
        System.out
                .println("MergeIntervals : " + Arrays.deepToString(mergeIntervals
                        .mergeSweepLine(new int[][] { { 4, 7 }, { 1, 4 } })));// [[1,7]]
    }

    // @formatter:off
    /*
     * https://leetcode.com/problems/merge-intervals/description/
     * 
     * Given an array of intervals where intervals[i] = [starti, endi], merge all
     * overlapping intervals, and return an array of the non-overlapping intervals
     * that cover all the intervals in the input.
     * 
     * 
     * 
     * Example 1:
     * 
     * Input:
     * int[][] intervals = new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}};
     * 
     * Output: [[1,6],[8,10],[15,18]]
     * Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].
     * Example 2:
     * 
     * Input:
     * int[][] intervals = new int[][]{{1, 4}, {4, 5}};
     * 
     * Output: [[1,5]]
     * Explanation: Intervals [1,4] and [4,5] are considered overlapping.
     * Example 3:
     * 
     * Input:
     * int[][] intervals = new int[][]{{4, 7}, {1, 4}};
     * 
     * Output: [[1,7]]
     * Explanation: Intervals [1,4] and [4,7] are considered overlapping.
     * 
     * 
     * Constraints:
     * 
     * 1 <= intervals.length <= 104
     * intervals[i].length == 2
     * 0 <= starti <= endi <= 104
     * 
     */
    // @formatter:on

    // @formatter:off
    /**
     * 
     * | Approach            | Time       | Space  | Code Complexity | Recommended?                                   |
     * |---------------------|------------|--------|-----------------|------------------------------------------------|
     * | Graph / Components  | O(n^2)     | O(n^2) | High            | (X) not for production - quadratic blow-up     |
     * 
     * @param intervals
     * @return
     */
    // @formatter:on
    public int[][] mergeGraphComponents(int[][] intervals) {
        int n = intervals.length;
        if (n == 0)
            return new int[0][];
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (overlaps(intervals[i], intervals[j])) {
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }
        boolean[] visited = new boolean[n];
        List<int[]> merged = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (visited[i])
                continue;
            int start = intervals[i][0], end = intervals[i][1];
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(i);
            visited[i] = true;
            while (!stack.isEmpty()) {
                int u = stack.pop();
                start = Math.min(start, intervals[u][0]);
                end = Math.max(end, intervals[u][1]);
                for (int v : adj.get(u))
                    if (!visited[v]) {
                        visited[v] = true;
                        stack.push(v);
                    }
            }
            merged.add(new int[] { start, end });
        }
        merged.sort((a, b) -> Integer.compare(a[0], b[0]));
        return merged.toArray(new int[0][]);
    }

    private boolean overlaps(int[] a, int[] b) {
        return a[0] <= b[1] && b[0] <= a[1];
    }

    // @formatter:off
    /**
     * 
     * | Approach            | Time       | Space  | Code Complexity | Recommended?                                   |
     * |---------------------|------------|--------|-----------------|------------------------------------------------|
     * | Sort + Linear Sweep | O(n log n) | O(n)   | Low             | (YES) best overall - simplest and optimal      |
     * 
     * @param intervals
     * @return
     */
    // @formatter:on
    public int[][] mergeSortLinearSweep(int[][] intervals) {
        int n = intervals.length;
        if (n == 0)
            return new int[0][];
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> result = new ArrayList<>();
        int[] current = { intervals[0][0], intervals[0][1] };
        for (int i = 1; i < n; i++) {
            int start = intervals[i][0], end = intervals[i][1];
            if (start <= current[1])
                current[1] = Math.max(current[1], end);
            else {
                result.add(current);
                current = new int[] { start, end };
            }
        }
        result.add(current);
        return result.toArray(new int[0][]);
    }

    // @formatter:off
    /**
     * 
     * | Approach            | Time       | Space  | Code Complexity | Recommended?                                   |
     * |---------------------|------------|--------|-----------------|------------------------------------------------|
     * | Sweep Line (events) | O(n log n) | O(n)   | Medium          | (OK) acceptable - same time, more memory/care  |
     * 
     * @param intervals
     * @return
     */
    // @formatter:on
    public int[][] mergeSweepLine(int[][] intervals) {
        int n = intervals.length;
        if (n == 0)
            return new int[0][];

        int[] start = new int[n], end = new int[n];
        for (int i = 0; i < n; i++) {
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }

        Arrays.sort(start);
        Arrays.sort(end);

        List<int[]> result = new ArrayList<>();
        int i = 0, j = 0, count = 0, segStart = 0;
        while (i < n) {
            if (start[i] <= end[j]) {
                if (count == 0)
                    segStart = start[i];
                count++;
                i++;
            } else {
                count--;
                j++;
                if (count == 0)
                    result.add(new int[] { segStart, end[j - 1] });
            }
        }
        while (j < n) {
            count--;
            if (count == 0)
                result.add(new int[] { segStart, end[n - 1] });
            j++;
        }
        return result.toArray(new int[0][]);
    }
}

// @formatter:off
/*
 * ============================================================
 * MERGE INTERVALS - DEEP DIVE EXPLANATION
 * ============================================================
 * (LeetCode 56 - Medium)
 *
 * ============================================================
 * 1. PROBLEM STATEMENT
 * ============================================================
 * ------------------------------------------------------------
 * What is the Problem?
 * ------------------------------------------------------------
 * You are given a collection of intervals, each defined by a start and an end
 * point. Some of these intervals overlap with one another. Your job is to fuse
 * every group of overlapping intervals into a single continuous interval, and
 * return the resulting non-overlapping set that still covers exactly the same
 * points on the number line.
 *
 * Two intervals overlap if they share at least one point - and crucially,
 * *touching* counts: [1,4] and [4,5] overlap at the point 4, so they merge
 * into [1,5].
 *
 * ------------------------------------------------------------
 * Input Format
 * ------------------------------------------------------------
 * int[][] intervals - an array of n intervals, where
 * intervals[i] = [start_i, end_i] and start_i <= end_i.
 *
 * ------------------------------------------------------------
 * Output Format
 * ------------------------------------------------------------
 * int[][] - the merged, non-overlapping intervals. Conventionally returned
 * sorted by start.
 *
 * ------------------------------------------------------------
 * Constraints
 * ------------------------------------------------------------
 * | Quantity                        | Bound                |
 * |---------------------------------|----------------------|
 * | 1 <= n <= 10^4                  | number of intervals  |
 * | 0 <= start_i <= end_i <= 10^4   | coordinate range     |
 *
 * ------------------------------------------------------------
 * What Exactly Needs to Be Computed?
 * ------------------------------------------------------------
 * Partition the intervals into maximal groups where each group is
 * *transitively connected* by overlap (A overlaps B, B overlaps C => A, B, C
 * are one group even if A and C don't directly overlap), then collapse each
 * group to [min start, max end].
 *
 * ------------------------------------------------------------
 * Quick Example
 * ------------------------------------------------------------
 *    Input : [[1,3],[2,6],[8,10],[15,18]]
 *    Output: [[1,6],[8,10],[15,18]]
 *
 * [1,3] and [2,6] overlap -> [1,6]. The other two touch nothing, so they pass
 * through unchanged.
 *
 * ============================================================
 * 2. INTUITION
 * ============================================================
 * ------------------------------------------------------------
 * Core Idea in Simple Terms
 * ------------------------------------------------------------
 * If you first line up all the intervals by their starting point, then any
 * interval that overlaps a given one MUST come immediately after it in that
 * order. Overlaps can no longer "hide" far away in the list - they're always
 * adjacent. So a single left-to-right pass, carrying one "current" interval
 * and stretching it whenever the next one bleeds into it, is enough.
 *
 * ------------------------------------------------------------
 * How a Human Reasons About It
 * ------------------------------------------------------------
 * Imagine highlighting date ranges on a calendar with a marker:
 *   1. Sort the ranges so you process them earliest-start first.
 *   2. Put your marker down on the first range.
 *   3. Look at the next range. Does its start fall at or before where your
 *      marker currently ends?
 *        - Yes -> keep dragging the marker to the right, out to the farther
 *          of the two ends.
 *        - No  -> there's a gap; lift the marker, record the block you just
 *          drew, and start a fresh block at this new range.
 *   4. Repeat to the end, then record the last block.
 *
 * ------------------------------------------------------------
 * What Makes This Tricky?
 * ------------------------------------------------------------
 * | Challenge              | Why it's tricky                                   |
 * |------------------------|---------------------------------------------------|
 * | Transitive overlap     | [1,5] swallows [2,3] which reaches to [4,8]; you  |
 * |                        | must chain merges, not just compare neighbors     |
 * |                        | pairwise once.                                    |
 * | Touching endpoints     | [1,4] and [4,5] share only the point 4. Whether   |
 * |                        | they merge depends on <= vs < - the problem wants |
 * |                        | them merged.                                      |
 * | Containment            | [1,10] fully contains [3,4]. The merged end must  |
 * |                        | be max(ends), never blindly the last end.         |
 * | Why sorting fixes it   | Without sorting, an overlapping partner can sit   |
 * |                        | anywhere, forcing quadratic pairwise checking.    |
 * |                        | Sorting localizes overlaps to adjacency.          |
 * | Extending the end      | After merging, extend using max(cur.end,next.end) |
 * |                        | because a later interval may end BEFORE the       |
 * |                        | current merged end (containment).                 |
 *
 * ============================================================
 * 3. APPROACH OVERVIEW
 * ============================================================
 * | # | Approach            | Key Idea                         | Best Used When        | Time       | Space   |
 * |---|---------------------|----------------------------------|-----------------------|------------|---------|
 * | 1 | Graph / Connected   | Build a graph (edge=overlap),    | Teaching "transitive  | O(n^2)     | O(n^2)  |
 * |   | Components          | find components, collapse each   | overlap=connectivity" |            |         |
 * | 2 | Sort + Linear Sweep | Sort by start, sweep once        | Almost always - the   | O(n log n) | O(n) OK |
 * |   | (optimal)           | extending a running interval     | standard answer       |            |         |
 * | 3 | Sweep Line (events) | Split into start/end events,     | You think in terms of | O(n log n) | O(n)    |
 * |   |                     | sort each, merge when open-count | events / coverage     |            |         |
 * |   |                     | returns to 0                     |                       |            |         |
 *
 * The dominant cost of both good approaches is the sort - O(n log n) - which is
 * optimal here, since merging intervals is at least as hard as sorting (a
 * sorting lower-bound reduction exists). Approach 2 is the winner on both axes:
 * it ties Approach 3 on time but needs only O(log n) auxiliary space beyond the
 * mandatory output (it can sort the input in place), whereas the event approach
 * allocates two O(n) arrays. Approach 1 is instructive but pays O(n^2) to build
 * the overlap graph and is never the production choice.
 *
 * ============================================================
 * 4. DETAILED SOLUTIONS IN JAVA
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1: Graph / Connected Components
 * ------------------------------------------------------------
 * Algorithm:
 *   1. Create one node per interval.
 *   2. For every pair (i, j), add an undirected edge if they overlap
 *      (a.start <= b.end && b.start <= a.end).
 *   3. Traverse the graph (DFS/BFS). Each connected component is one merged
 *      interval.
 *   4. For each component, the merged interval is [min of starts, max of ends].
 *   5. Sort the components by start and return.
 *
 *    import java.util.*;
 *
 *    public class MergeIntervalsGraph {
 *
 *        public int[][] merge(int[][] intervals) {
 *            int n = intervals.length;
 *            if (n == 0) return new int[0][];
 *
 *            // 1-2. Build adjacency: edge iff two intervals overlap.
 *            List<List<Integer>> adj = new ArrayList<>();
 *            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
 *            for (int i = 0; i < n; i++)
 *                for (int j = i + 1; j < n; j++)
 *                    if (overlaps(intervals[i], intervals[j])) {
 *                        adj.get(i).add(j);
 *                        adj.get(j).add(i);
 *                    }
 *
 *            // 3-4. DFS each component; collapse to [minStart, maxEnd].
 *            boolean[] visited = new boolean[n];
 *            List<int[]> merged = new ArrayList<>();
 *            for (int i = 0; i < n; i++) {
 *                if (visited[i]) continue;
 *                int start = intervals[i][0], end = intervals[i][1];
 *                Deque<Integer> stack = new ArrayDeque<>();
 *                stack.push(i);
 *                visited[i] = true;
 *                while (!stack.isEmpty()) {
 *                    int u = stack.pop();
 *                    start = Math.min(start, intervals[u][0]);
 *                    end   = Math.max(end,   intervals[u][1]);
 *                    for (int v : adj.get(u))
 *                        if (!visited[v]) { visited[v] = true; stack.push(v); }
 *                }
 *                merged.add(new int[]{start, end});
 *            }
 *
 *            // 5. Sort components by start for a canonical answer.
 *            merged.sort((a, b) -> Integer.compare(a[0], b[0]));
 *            return merged.toArray(new int[0][]);
 *        }
 *
 *        private boolean overlaps(int[] a, int[] b) {
 *            return a[0] <= b[1] && b[0] <= a[1];
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] in = {{1,3},{2,6},{8,10},{15,18}};
 *            System.out.println(Arrays.deepToString(new MergeIntervalsGraph().merge(in)));
 *            // [[1, 6], [8, 10], [15, 18]]
 *        }
 *    }
 *
 * The overlap test a.start <= b.end && b.start <= a.end is the standard
 * two-sided condition: neither interval ends before the other begins. Using <=
 * (not <) makes touching intervals count as overlapping.
 *
 * ------------------------------------------------------------
 * Approach 2: Sort + Linear Sweep (optimal)
 * ------------------------------------------------------------
 * Algorithm:
 *   1. Sort intervals by start ascending.
 *   2. Seed a current interval with the first (smallest-start) interval.
 *   3. For each subsequent interval:
 *        - If its start <= current.end, it overlaps/touches -> extend
 *          current.end = max(current.end, its end).
 *        - Otherwise, there's a gap -> push current to the result, and make
 *          this interval the new current.
 *   4. After the loop, push the final current.
 *
 *    import java.util.*;
 *
 *    public class MergeIntervalsSort {
 *
 *        public int[][] merge(int[][] intervals) {
 *            int n = intervals.length;
 *            if (n == 0) return new int[0][];
 *
 *            // 1. Sort by start ascending.
 *            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
 *
 *            List<int[]> result = new ArrayList<>();
 *            // 2. Seed current with the first interval (copy so we don't mutate input).
 *            int[] current = {intervals[0][0], intervals[0][1]};
 *
 *            // 3. Sweep once.
 *            for (int i = 1; i < n; i++) {
 *                int start = intervals[i][0], end = intervals[i][1];
 *                if (start <= current[1]) {          // overlap or touch
 *                    current[1] = Math.max(current[1], end);
 *                } else {                            // gap: close and restart
 *                    result.add(current);
 *                    current = new int[]{start, end};
 *                }
 *            }
 *            // 4. Don't forget the last block.
 *            result.add(current);
 *
 *            return result.toArray(new int[0][]);
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] in = {{1,3},{2,6},{8,10},{15,18}};
 *            System.out.println(Arrays.deepToString(new MergeIntervalsSort().merge(in)));
 *            // [[1, 6], [8, 10], [15, 18]]
 *        }
 *    }
 *
 * current[1] = Math.max(...) is the containment guard: without max, a contained
 * interval like [3,4] inside [1,10] would wrongly shrink the end to 4.
 *
 * ------------------------------------------------------------
 * Approach 3: Sweep Line (events)
 * ------------------------------------------------------------
 * Algorithm:
 *   1. Extract all starts into one array and all ends into another.
 *   2. Sort both arrays independently.
 *   3. Sweep with two pointers i (starts) and j (ends) and a running count of
 *      open intervals:
 *        - If the next start <= the next end, a new interval opens: if count was
 *          0, record the segment start; increment count, advance i.
 *        - Otherwise an interval closes: decrement count, advance j; when count
 *          hits 0, the segment [segStart, that end] is complete.
 *   4. Flush any still-open intervals at the end (they all close at max end).
 *
 *    import java.util.*;
 *
 *    public class MergeIntervalsSweep {
 *
 *        public int[][] merge(int[][] intervals) {
 *            int n = intervals.length;
 *            if (n == 0) return new int[0][];
 *
 *            // 1. Separate the coordinates.
 *            int[] starts = new int[n], ends = new int[n];
 *            for (int i = 0; i < n; i++) {
 *                starts[i] = intervals[i][0];
 *                ends[i]   = intervals[i][1];
 *            }
 *            // 2. Sort each independently.
 *            Arrays.sort(starts);
 *            Arrays.sort(ends);
 *
 *            // 3. Two-pointer sweep on the sorted event streams.
 *            List<int[]> result = new ArrayList<>();
 *            int i = 0, j = 0, count = 0, segStart = 0;
 *            while (i < n) {
 *                if (starts[i] <= ends[j]) {          // an interval opens
 *                    if (count == 0) segStart = starts[i];
 *                    count++;
 *                    i++;
 *                } else {                             // an interval closes
 *                    count--;
 *                    j++;
 *                    if (count == 0) result.add(new int[]{segStart, ends[j - 1]});
 *                }
 *            }
 *            // 4. Flush the final open segment.
 *            while (j < n) {
 *                count--;
 *                if (count == 0) result.add(new int[]{segStart, ends[n - 1]});
 *                j++;
 *            }
 *            return result.toArray(new int[0][]);
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] in = {{1,3},{2,6},{8,10},{15,18}};
 *            System.out.println(Arrays.deepToString(new MergeIntervalsSweep().merge(in)));
 *            // [[1, 6], [8, 10], [15, 18]]
 *        }
 *    }
 *
 * The <= in starts[i] <= ends[j] makes touching intervals merge (a start
 * landing exactly on an end keeps count from dropping to 0). Decoupling starts
 * from ends is legal because the *count* of simultaneously-open intervals
 * doesn't depend on which specific start pairs with which end - only on how many
 * boundaries of each type we've passed.
 *
 * ============================================================
 * 5. TIME & SPACE COMPLEXITY
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1 - Graph / Connected Components
 * ------------------------------------------------------------
 * Time O(n^2): the double loop building edges compares all ~n^2/2 pairs. DFS
 * then visits each node once and each edge once - but there can be O(n^2) edges
 * (every interval overlapping every other), so traversal is also O(n^2). Total
 * O(n^2).
 * Space O(n^2): the adjacency list stores up to O(n^2) edges in the all-overlap
 * case; plus O(n) for visited and the DFS stack.
 * Numeric feel: n = 10^4 -> up to ~5 x 10^7 pair checks, and the adjacency list
 * could balloon to ~10^8 entries - memory-dangerous.
 *
 * ------------------------------------------------------------
 * Approach 2 - Sort + Linear Sweep (optimal)
 * ------------------------------------------------------------
 * Time O(n log n): the sort dominates at O(n log n); the single sweep is O(n).
 * Total O(n log n).
 * Space O(n): the output list holds up to n intervals (mandatory). Auxiliary
 * space beyond output is just O(log n) for the sort's recursion - and the input
 * can be sorted in place.
 * Numeric feel: n = 10^4 -> n log n ~= 10^4 x 13.3 ~= 1.3 x 10^5 operations.
 * Instant.
 *
 * ------------------------------------------------------------
 * Approach 3 - Sweep Line (events)
 * ------------------------------------------------------------
 * Time O(n log n): two independent sorts, each O(n log n); the two-pointer
 * sweep is O(n).
 * Space O(n): two coordinate arrays of size n, plus the O(n) output.
 * Numeric feel: n = 10^4 -> two sorts ~= 2.6 x 10^5 operations, plus 2 x 10^4
 * array cells.
 *
 * ============================================================
 * 6. COMPLEXITY COMPARISON GRAPH
 * ============================================================
 * TIME - Size of input data (n)  vs  Time to complete
 * time |                               / Graph  O(n^2)             Bad
 *      |                            /
 *      |                         /
 *      |                      /
 *      |                   /
 *      |                /        ____ Sort   O(n log n)  Fair  [optimal]
 *      |             /     __/‾‾‾____ Sweep  O(n log n)  Fair
 *      |          / __/‾‾‾‾
 *      |      /_/‾‾
 *      |  /_/‾
 *      |/‾
 *      +----------------------------------------> n
 *        small                            large
 *
 * SPACE - Size of input data (n)  vs  Memory used
 *  mem |                               / Graph  O(n^2)             Bad
 *      |                            /
 *      |                         /
 *      |                      /
 *      |                   /
 *      |                /
 *      |             /       _______ Sweep  O(n)  Good
 *      |          /  ___/‾‾‾‾_______ Sort   O(n)  Good  [optimal]
 *      |      /_/‾‾‾‾‾
 *      |  /_/‾
 *      |/‾
 *      +----------------------------------------> n
 *        small                            large
 *
 * On time, Sort and Sweep tie as [optimal] at O(n log n) while Graph scales
 * badly at O(n^2); on space, Sort is [optimal] because it needs only O(log n)
 * auxiliary memory (in-place sort) versus Sweep's two O(n) event arrays - so
 * Sort wins overall, with Sweep a close second and Graph dominated on both axes.
 *
 * ============================================================
 * 7. COMPLETE WORKED EXAMPLES
 * ============================================================
 * Input for all three: [[1,3],[2,6],[8,10],[15,18]].
 *
 * ------------------------------------------------------------
 * Approach 1 - Graph / Connected Components
 * ------------------------------------------------------------
 * Overlap edges (using a.start <= b.end && b.start <= a.end):
 *    [1,3]-[2,6]  overlap (2<=3)      -> edge 0-1
 *    [1,3]-[8,10] no                  (8 > 3)
 *    ... [8,10] and [15,18] isolated
 * Components:
 *    {0,1} -> min start = 1, max end = 6  -> [1,6]
 *    {2}   -> [8,10]
 *    {3}   -> [15,18]
 * Sort by start -> [[1,6],[8,10],[15,18]]  (correct)
 *
 * ------------------------------------------------------------
 * Approach 2 - Sort + Linear Sweep
 * ------------------------------------------------------------
 * Already sorted by start. current = [1,3].
 * | i | interval | start <= cur.end? | action              | current  | result             |
 * |---|----------|-------------------|---------------------|----------|--------------------|
 * | 1 | [2,6]    | 2 <= 3 yes        | extend end->max(3,6)| [1,6]    | []                 |
 * | 2 | [8,10]   | 8 <= 6 no         | push, restart       | [8,10]   | [[1,6]]            |
 * | 3 | [15,18]  | 15 <= 10 no       | push, restart       | [15,18]  | [[1,6],[8,10]]     |
 * | - | end      | -                 | push final          | -        | [[1,6],[8,10],[15,18]] |
 * Output [[1,6],[8,10],[15,18]]  (correct)
 *
 * ------------------------------------------------------------
 * Approach 3 - Sweep Line (events)
 * ------------------------------------------------------------
 * starts sorted = [1, 2, 8, 15]
 * ends   sorted = [3, 6, 10, 18]
 * | step | compare            | branch                | count | segStart | result                 |
 * |------|--------------------|-----------------------|-------|----------|------------------------|
 * | 1    | start1 <= end3     | open                  | 1     | 1        | -                      |
 * | 2    | start2 <= end3     | open                  | 2     | 1        | -                      |
 * | 3    | start8 <= end3? no | close                 | 1     | 1        | -                      |
 * | 4    | start8 <= end6? no | close 0 -> emit [1,6] | 0     | 1        | [[1,6]]                |
 * | 5    | start8 <= end10    | open                  | 1     | 8        | -                      |
 * | 6    | start15<=end10? no | close 0 -> emit [8,10]| 0     | 8        | [[1,6],[8,10]]         |
 * | 7    | start15 <= end18   | open                  | 1     | 15       | -                      |
 * | 8    | i exhausted, flush | close 0 -> emit[15,18]| 0     | 15       | [[1,6],[8,10],[15,18]] |
 * Output [[1,6],[8,10],[15,18]]  (correct)
 *
 * ============================================================
 * 8. EDGE CASES
 * ============================================================
 * | Edge Case              | Input                        | Expected Output    | How Handled                                   |
 * |------------------------|------------------------------|--------------------|-----------------------------------------------|
 * | Single interval        | [[1,1]]                      | [[1,1]]            | Loop body never runs; final add emits it.     |
 * | Two touching endpoints | [[1,4],[4,5]]                | [[1,5]]            | <= treats 4 <= 4 as overlap, so they merge.   |
 * | Full containment       | [[1,10],[3,4]]               | [[1,10]]           | max(cur.end,end) keeps larger end.            |
 * | Completely disjoint    | [[1,2],[5,6]]                | [[1,2],[5,6]]      | Gap detected (5 > 2), first pushed, restart.  |
 * | Unsorted/reverse order | [[4,5],[1,3],[2,6]]          | [[1,6]]            | Sort first re-localizes overlaps to adjacency.|
 * | One swallows all       | [[2,3],[4,5],[6,7],[1,10]]   | [[1,10]]           | After sort, [1,10] leads and max keeps growing|
 *
 * ============================================================
 * 9. APPROACH RISK MITIGATION
 * ============================================================
 * | Approach                     | Risk                                          | Mitigation                                    |
 * |------------------------------|-----------------------------------------------|-----------------------------------------------|
 * | Graph / Connected Components | O(n^2) time and memory blow up at n=10^4;     | Only use for pedagogy or tiny n; switch to    |
 * |                              | adjacency list can hit ~10^8 entries          | sort-sweep for real inputs.                   |
 * | Sort + Linear Sweep          | Forgetting the final push, or using cur.end   | Always add current after the loop; always     |
 * |                              | instead of max(...) on containment            | extend with Math.max.                         |
 * | Sweep Line (events)          | Off-by-one closing the last segment; using    | Flush remaining j after the loop; use <= so   |
 * |                              | < instead of <= splits touching intervals     | equal boundaries merge.                       |
 *
 * ============================================================
 * 10. FINAL SUMMARY
 * ============================================================
 * | Approach            | Time       | Space  | Code Complexity | Recommended?                                   |
 * |---------------------|------------|--------|-----------------|------------------------------------------------|
 * | Graph / Components  | O(n^2)     | O(n^2) | High            | (X) not for production - quadratic blow-up     |
 * | Sort + Linear Sweep | O(n log n) | O(n)   | Low             | (YES) best overall - simplest and optimal      |
 * | Sweep Line (events) | O(n log n) | O(n)   | Medium          | (OK) acceptable - same time, more memory/care  |
 *
 * Recommended Approach: Sort + Linear Sweep - optimal O(n log n) time, O(log n)
 * auxiliary space, and the least code to get right.
 *
 * What to Remember: The whole problem collapses once you SORT BY START -
 * overlaps become adjacency, so one linear pass carrying a running interval
 * solves it. Guard the merge with next.start <= current.end (use <= so touching
 * merges) and extend with current.end = max(current.end, next.end) to survive
 * containment, and never forget to emit the final interval after the loop.
 */
// @formatter:on
