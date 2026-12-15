package Array;

import java.util.Arrays;

public class MinimumNumberOfArrowsToBurstBalloons {
    public static void main(String[] args) {
        MinimumNumberOfArrowsToBurstBalloons minimumNumberOfArrowsToBurstBalloons = new MinimumNumberOfArrowsToBurstBalloons();
        System.out.println("MinimumNumberOfArrowsToBurstBalloons : " + minimumNumberOfArrowsToBurstBalloons
                .findMinArrowShotsBruteForce(new int[][] { { 10, 16 }, { 2, 8 }, { 1, 6 }, { 7, 12 } }));// 2
        System.out.println("MinimumNumberOfArrowsToBurstBalloons : " + minimumNumberOfArrowsToBurstBalloons
                .findMinArrowShotsBruteForce(new int[][] { { 1, 2 }, { 3, 4 }, { 5, 6 }, { 7, 8 } }));// 4
        System.out.println("MinimumNumberOfArrowsToBurstBalloons : " + minimumNumberOfArrowsToBurstBalloons
                .findMinArrowShotsBruteForce(new int[][] { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 4, 5 } }));// 2
        System.out.println("-------------------------------------------");
        System.out.println("MinimumNumberOfArrowsToBurstBalloons : " + minimumNumberOfArrowsToBurstBalloons
                .findMinArrowShotsSortGreedySweep(new int[][] { { 10, 16 }, { 2, 8 }, { 1, 6 }, { 7, 12 } }));// 2
        System.out.println("MinimumNumberOfArrowsToBurstBalloons : " + minimumNumberOfArrowsToBurstBalloons
                .findMinArrowShotsSortGreedySweep(new int[][] { { 1, 2 }, { 3, 4 }, { 5, 6 }, { 7, 8 } }));// 4
        System.out.println("MinimumNumberOfArrowsToBurstBalloons : " + minimumNumberOfArrowsToBurstBalloons
                .findMinArrowShotsSortGreedySweep(new int[][] { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 4, 5 } }));// 2
    }

    // @formatter:off
    /**
     * 
     * https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/description/
     * 
     * There are some spherical balloons taped onto a flat wall that represents the
     * XY-plane. The balloons are represented as a 2D integer array points where
     * points[i] = [xstart, xend] denotes a balloon whose horizontal diameter
     * stretches between xstart and xend. You do not know the exact y-coordinates of
     * the balloons.
     * 
     * Arrows can be shot up directly vertically (in the positive y-direction) from
     * different points along the x-axis. A balloon with xstart and xend is burst by
     * an arrow shot at x if xstart <= x <= xend. There is no limit to the number of
     * arrows that can be shot. A shot arrow keeps traveling up infinitely, bursting
     * any balloons in its path.
     * 
     * Given the array points, return the minimum number of arrows that must be shot
     * to burst all balloons.
     * 
     * 
     * 
     * Example 1:
     * 
     * Input:
     * int[][] points = new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}};
     * 
     * Output: 2
     * Explanation: The balloons can be burst by 2 arrows:
     * - Shoot an arrow at x = 6, bursting the balloons [2,8] and [1,6].
     * - Shoot an arrow at x = 11, bursting the balloons [10,16] and [7,12].
     * Example 2:
     * 
     * Input:
     * int[][] points = new int[][]{{1, 2}, {3, 4}, {5, 6}, {7, 8}};
     * 
     * Output: 4
     * Explanation: One arrow needs to be shot for each balloon for a total of 4
     * arrows.
     * Example 3:
     * 
     * Input:
     * int[][] points = new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 5}};
     * 
     * Output: 2
     * Explanation: The balloons can be burst by 2 arrows:
     * - Shoot an arrow at x = 2, bursting the balloons [1,2] and [2,3].
     * - Shoot an arrow at x = 4, bursting the balloons [3,4] and [4,5].
     * 
     * 
     * Constraints:
     * 
     * 1 <= points.length <= 105
     * points[i].length == 2
     * -231 <= xstart < xend <= 231 - 1
     * 
     * 
     */
    // @formatter:on

    // @formatter:off
    /**
     * 
     * | Approach                       | Time       | Space    | Code Complexity | Recommended?                                   |
     * |--------------------------------|------------|----------|-----------------|------------------------------------------------|
     * | Brute force - min-end selection| O(n^2)     | O(n)     | Low-moderate    | NO - times out at scale; teaching aid only     |
     * 
     * @param points
     * @return
     */
    // @formatter:on
    public int findMinArrowShotsBruteForce(int[][] points) {
        int n = points.length;
        if (n == 0)
            return 0;
        boolean[] used = new boolean[n];
        int arrows = 0;
        int remaining = n;
        while (remaining > 0) {
            long minEnd = Integer.MAX_VALUE;
            int idx = -1;
            for (int i = 0; i < n; i++) {
                if (!used[i] && points[i][1] < minEnd) {
                    minEnd = points[i][1];
                    idx = i;
                }
            }
            arrows++;
            int arrowPos = points[idx][1];
            for (int j = 0; j < n; j++) {
                if (!used[j] && points[j][0] <= arrowPos) {
                    used[j] = true;
                    remaining--;
                }
            }
        }
        return arrows;
    }

    // @formatter:off
    /**
     * 
     * | Approach                       | Time       | Space    | Code Complexity | Recommended?                                   |
     * |--------------------------------|------------|----------|-----------------|------------------------------------------------|
     * | Sort by end + greedy sweep     | O(n log n) | O(log n) | Low             | YES (best) - best on both time and space; the  |
     * |                                |            |          |                 | production answer                              |
     * 
     * @param points
     * @return
     */
    // @formatter:on
    public int findMinArrowShotsSortGreedySweep(int[][] points) {
        if (points.length == 0)
            return 0;
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));
        int arrows = 1;
        int arrowPos = points[0][1];
        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > arrowPos) {
                arrows++;
                arrowPos = points[i][1];
            }
        }
        return arrows;
    }
}

// @formatter:off
/*
 * ============================================================
 * MINIMUM NUMBER OF ARROWS TO BURST BALLOONS - DEEP DIVE EXPLANATION
 * ============================================================
 *
 * ============================================================
 * 1. PROBLEM STATEMENT
 * ============================================================
 * ------------------------------------------------------------
 * What is the Problem?
 * ------------------------------------------------------------
 * You are given a set of spherical balloons taped to a wall, represented on a
 * number line by their horizontal diameters. Each balloon spans a closed
 * interval [xstart, xend]. You shoot arrows vertically (straight up) from points
 * along the x-axis. An arrow shot at position x travels upward forever and bursts
 * EVERY balloon whose interval contains x - i.e. every balloon with
 * xstart <= x <= xend. You want to burst ALL balloons using the FEWEST arrows.
 * This is LeetCode 452, difficulty Medium.
 *
 * ------------------------------------------------------------
 * Input Format
 * ------------------------------------------------------------
 * A 2-D integer array int[][] points, where points[i] = [xstart, xend] is the
 * horizontal span of balloon i.
 *
 * ------------------------------------------------------------
 * Output Format
 * ------------------------------------------------------------
 * A single int - the minimum number of arrows needed to burst every balloon.
 *
 * ------------------------------------------------------------
 * Constraints
 * ------------------------------------------------------------
 *   - 1 <= points.length <= 10^5
 *   - points[i].length == 2
 *   - -2^31 <= xstart <= xend <= 2^31 - 1  (endpoints span the entire int range)
 *
 * ------------------------------------------------------------
 * What Exactly Needs to Be Computed?
 * ------------------------------------------------------------
 * The minimum number of points (arrow positions) such that every interval
 * contains at least one chosen point. This is the classic "minimum points to
 * stab all intervals" problem.
 *
 * ------------------------------------------------------------
 * Quick Example
 * ------------------------------------------------------------
 * points = [[10,16],[2,8],[1,6],[7,12]]  ->  2
 * One arrow at x = 6 bursts [1,6] and [2,8]; another at x = 12 bursts [7,12] and
 * [10,16].
 *
 * ============================================================
 * 2. INTUITION
 * ============================================================
 * ------------------------------------------------------------
 * Core Idea in Simple Terms
 * ------------------------------------------------------------
 * If several balloons overlap at a common x-position, one arrow there pops all of
 * them. So you want to place each arrow where it does the most good, and the
 * winning trick is to be GREEDY ABOUT RIGHT EDGES: always plant an arrow at the
 * earliest-ending balloon's right edge, because that position is the last chance
 * to hit that balloon and still overlaps as many later balloons as possible.
 *
 * ------------------------------------------------------------
 * How a Human Reasons About It
 * ------------------------------------------------------------
 *   1. Line the balloons up and think about the one that ENDS FIRST (smallest
 *      xend). That balloon must be hit by some arrow.
 *   2. The cheapest place to hit it - without wasting reach - is exactly at its
 *      right edge xend. Placing the arrow any further left only loses overlap
 *      with later balloons; any further right misses this balloon entirely.
 *   3. Fire there. That single arrow also bursts every other balloon that starts
 *      at or before this xend.
 *   4. Throw away all balloons that arrow burst. You're left with a smaller
 *      version of the same problem. Repeat: find the new earliest-ending balloon,
 *      fire at its right edge, and so on.
 *   5. Each arrow you're forced to fire corresponds to a balloon that started
 *      AFTER your last arrow's position - proof the arrow was truly necessary.
 *
 * ------------------------------------------------------------
 * What Makes This Tricky?
 * ------------------------------------------------------------
 * | Challenge                     | Why it's tricky                              |
 * |-------------------------------|----------------------------------------------|
 * | Choosing the arrow position   | Firing at a start, a midpoint, or "wherever  |
 * |                               | most balloons overlap now" feels natural but |
 * |                               | isn't provably optimal; only sort-by-end,    |
 * |                               | fire-at-end is.                              |
 * | Sort key: start vs end        | Sorting by xstart leads to a subtly          |
 * |                               | different (easier-to-get-wrong) invariant;   |
 * |                               | sorting by xend gives the clean rule.        |
 * | Touching endpoints burst      | [1,2] and [2,3] share point 2, so one arrow  |
 * |                               | handles both - the test must be <=, not <.   |
 * | Integer overflow in comparator| Endpoints span the full int range, so        |
 * |                               | a[1] - b[1] can overflow and corrupt the     |
 * |                               | ordering. Must use Integer.compare.          |
 *
 * ============================================================
 * 3. APPROACH OVERVIEW
 * ============================================================
 * | # | Approach                     | Key Idea                        | Best Used When              | Time        | Space     |
 * |---|------------------------------|---------------------------------|-----------------------------|-------------|-----------|
 * | 1 | Brute force - repeated       | Each round, scan for smallest   | Understanding WHY the       | O(n^2)      | O(n)      |
 * |   | min-end selection            | unburst right edge, fire there, | greedy is correct, tiny     |             |           |
 * |   |                              | mark everything it bursts       | inputs                      |             |           |
 * | 2 | Sort by end + greedy sweep   | Sort once by xend; fire at the  | Always - this is the        | O(n log n)  | O(log n)  |
 * |   | (OPTIMAL)                    | current end, add an arrow only  | production answer           |             |           |
 * |   |                              | when a balloon starts beyond it |                             |             |           |
 *
 * Both approaches encode the EXACT SAME greedy insight ("fire at the
 * earliest-ending balloon's right edge"). The difference is purely mechanical:
 * the brute force re-scans all remaining balloons every round to find the next
 * minimum end - up to n rounds of O(n) work each - while the sorted version
 * pre-orders the balloons once so a single left-to-right pass suffices.
 * Approach 2 wins BOTH axes (O(n log n) < O(n^2) on time, O(log n) < O(n) on
 * space), so it is the unambiguous optimal. Prefer it in every situation; keep
 * Approach 1 only as a mental model for the correctness proof.
 *
 * ============================================================
 * 4. DETAILED SOLUTIONS IN JAVA
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1: Brute Force - Repeated Min-End Selection
 * ------------------------------------------------------------
 * Algorithm, step by step:
 *   1. Keep a used[] flag per balloon and a remaining counter.
 *   2. While balloons remain unburst:
 *      a. Scan all unburst balloons for the smallest right edge xend; call it
 *         arrowPos.
 *      b. Increment the arrow count and fire at arrowPos.
 *      c. Since arrowPos is the MINIMUM remaining end, every unburst balloon has
 *         xend >= arrowPos automatically, so a balloon is burst iff its
 *         xstart <= arrowPos. Mark all such balloons used.
 *   3. Return the arrow count.
 *
 *     import java.util.*;
 *
 *     public class BalloonsBrute {
 *         public static int findMinArrowShots(int[][] points) {
 *             int n = points.length;
 *             if (n == 0) return 0;
 *
 *             boolean[] used = new boolean[n];
 *             int arrows = 0;
 *             int remaining = n;
 *
 *             while (remaining > 0) {
 *                 // (a) find the smallest right edge among unburst balloons.
 *                 // long guards against Integer.MAX_VALUE being a real endpoint.
 *                 long minEnd = Long.MAX_VALUE;
 *                 int idx = -1;
 *                 for (int i = 0; i < n; i++) {
 *                     if (!used[i] && points[i][1] < minEnd) {
 *                         minEnd = points[i][1];
 *                         idx = i;
 *                     }
 *                 }
 *
 *                 // (b) fire an arrow at that right edge.
 *                 arrows++;
 *                 int arrowPos = points[idx][1];
 *
 *                 // (c) burst every unburst balloon starting at or before arrow.
 *                 for (int j = 0; j < n; j++) {
 *                     if (!used[j] && points[j][0] <= arrowPos) {
 *                         used[j] = true;
 *                         remaining--;
 *                     }
 *                 }
 *             }
 *             return arrows;
 *         }
 *
 *         public static void main(String[] args) {
 *             int[][] points = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
 *             System.out.println(findMinArrowShots(points)); // 2
 *         }
 *     }
 *
 * Why the burst test collapses to points[j][0] <= arrowPos: arrowPos is chosen as
 * the MINIMUM remaining xend, so every remaining balloon satisfies
 * xend >= arrowPos by construction. The full membership test
 * xstart <= arrowPos <= xend therefore reduces to just its left half.
 *
 * ------------------------------------------------------------
 * Approach 2: Sort by End + Greedy Sweep (OPTIMAL)
 * ------------------------------------------------------------
 * Algorithm, step by step:
 *   1. Sort the balloons by their right edge xend ascending, using
 *      Integer.compare to avoid overflow.
 *   2. Fire the first arrow at the first (earliest-ending) balloon's xend; set
 *      arrowPos to it. Start the count at 1.
 *   3. Walk the rest left to right. For each balloon, if its xstart <= arrowPos,
 *      the current arrow already bursts it - skip. Otherwise it starts strictly
 *      beyond the arrow's reach, so fire a NEW arrow at this balloon's xend and
 *      update arrowPos.
 *   4. Return the count.
 *
 *     import java.util.*;
 *
 *     public class BalloonsGreedy {
 *         public static int findMinArrowShots(int[][] points) {
 *             if (points.length == 0) return 0;
 *
 *             // Sort by right edge. Integer.compare avoids (a[1] - b[1]) overflow
 *             // when endpoints span the full int range.
 *             Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));
 *
 *             int arrows = 1;
 *             long arrowPos = points[0][1]; // right edge of earliest-ending balloon
 *
 *             for (int i = 1; i < points.length; i++) {
 *                 if (points[i][0] > arrowPos) {
 *                     // starts beyond the current arrow: need a new one
 *                     arrows++;
 *                     arrowPos = points[i][1];
 *                 }
 *                 // else: current arrow already bursts it, do nothing
 *             }
 *             return arrows;
 *         }
 *
 *         public static void main(String[] args) {
 *             int[][] points = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
 *             System.out.println(findMinArrowShots(points)); // 2
 *         }
 *     }
 *
 * The strict > in points[i][0] > arrowPos is the counterpart of the inclusive
 * burst rule: a balloon with xstart == arrowPos is still pierced (touching
 * counts), so only a start STRICTLY greater than arrowPos forces a new arrow.
 *
 * ============================================================
 * 5. TIME & SPACE COMPLEXITY
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1: Brute Force
 * ------------------------------------------------------------
 *   - Time - O(n^2). Each while round bursts at least one balloon (the min-end
 *     balloon itself), so there are at most n rounds. Every round does two O(n)
 *     scans (find min end, then mark bursts) -> O(n) per round x O(n) rounds =
 *     O(n^2).
 *   - Space - O(n). The used[] boolean array of length n. No recursion,
 *     everything else is scalar.
 *   - Numeric feel: n = 1,000 -> up to ~1,000 x 2,000 = 2,000,000 element
 *     touches. n = 10^5 -> up to ~2 x 10^10 operations - far too slow for the
 *     constraint ceiling, which is exactly why it's a teaching baseline.
 *
 * ------------------------------------------------------------
 * Approach 2: Sort by End + Greedy Sweep
 * ------------------------------------------------------------
 *   - Time - O(n log n). The Arrays.sort dominates at O(n log n); the single
 *     sweep afterward is O(n). Total O(n log n).
 *   - Space - O(log n). Beyond the input, only a few scalars; the cost is the
 *     sort's bookkeeping (O(log n) recursion depth for the comparator-based sort).
 *   - Numeric feel: n = 1,000 -> ~1,000 x 10 = 10,000 comparisons for the sort
 *     plus 1,000 sweep steps. n = 10^5 -> ~10^5 x 17 ~= 1.7 x 10^6 - comfortably
 *     within limits.
 *
 * ============================================================
 * 6. COMPLEXITY COMPARISON GRAPH
 * ============================================================
 *
 *   TIME - Size of input data (n)  vs  Time to complete
 *   time |                                    / Brute  O(n^2)          Bad
 *        |                                 /
 *        |                              /
 *        |                           /
 *        |                        /
 *        |                     /
 *        |                  /
 *        |               /          ______________ Greedy O(n log n) Fair  OPTIMAL
 *        |            /      ___/‾‾‾
 *        |         / __/‾‾‾‾
 *        |      /_/‾‾
 *        |  /_/‾
 *        |/‾
 *        +----------------------------------------------> n
 *          small                                  large
 *
 *   SPACE - Size of input data (n)  vs  Memory used
 *    mem |                                       / Brute  O(n)  Good
 *        |                                    /
 *        |                                 /
 *        |                              /
 *        |                           /
 *        |                        /
 *        |                     /
 *        |                  /
 *        |               /
 *        |            /
 *        |         /
 *        |      /         _______________________ Greedy O(log n) Excellent OPTIMAL
 *        |  / __/‾‾‾‾‾‾‾‾‾
 *        |/‾
 *        +----------------------------------------------> n
 *          small                                  large
 *
 * Reading them off: the greedy sweep is OPTIMAL on BOTH axes - it grows as
 * O(n log n) in time (versus the brute force's steep O(n^2)) and uses only
 * O(log n) memory (versus O(n)), so there is no trade-off to weigh and no reason
 * to prefer the brute force outside of learning the proof.
 *
 * ============================================================
 * 7. COMPLETE WORKED EXAMPLES
 * ============================================================
 * Input for both: points = [[10,16],[2,8],[1,6],[7,12]].
 * Original indices: 0=[10,16], 1=[2,8], 2=[1,6], 3=[7,12]. Expected output: 2.
 *
 * ------------------------------------------------------------
 * Approach 1 trace (Brute Force - repeated min-end selection)
 * ------------------------------------------------------------
 * Start: used=[F,F,F,F], remaining=4, arrows=0.
 *
 *   - Round 1: scan unburst ends {16, 8, 6, 12} -> min end is 6 at index 2.
 *     Fire -> arrows=1, arrowPos=6.
 *     Burst all unburst with xstart <= 6: index 1 (xstart=2 yes), index 2
 *     (xstart=1 yes). Index 0 (10) and 3 (7) survive.
 *     used=[F,T,T,F], remaining=2.
 *   - Round 2: scan unburst ends {16, 12} -> min end is 12 at index 3.
 *     Fire -> arrows=2, arrowPos=12.
 *     Burst all unburst with xstart <= 12: index 0 (10 yes), index 3 (7 yes).
 *     used=[T,T,T,T], remaining=0.
 *   - Loop ends. Return 2. (correct)
 *
 * ------------------------------------------------------------
 * Approach 2 trace (Sort by End + Greedy Sweep)
 * ------------------------------------------------------------
 * Sort by xend: [1,6] (end 6), [2,8] (end 8), [7,12] (end 12), [10,16] (end 16).
 *
 * | Step | Balloon | xstart > arrowPos? | Action                 | arrows | arrowPos |
 * |------|---------|--------------------|------------------------|--------|----------|
 * | init | [1,6]   | -                  | fire first arrow at 6  | 1      | 6        |
 * | i=1  | [2,8]   | 2 > 6? No          | already burst, skip    | 1      | 6        |
 * | i=2  | [7,12]  | 7 > 6? Yes         | new arrow at end 12    | 2      | 12       |
 * | i=3  | [10,16] | 10 > 12? No        | already burst, skip    | 2      | 12       |
 *
 * Return 2. (correct) Both approaches agree, matching the verified run.
 *
 * ============================================================
 * 8. EDGE CASES
 * ============================================================
 * | Edge Case               | Input                        | Expected | How Handled                                            |
 * |-------------------------|------------------------------|----------|--------------------------------------------------------|
 * | Single balloon          | [[7,12]]                     | 1        | Greedy inits arrows=1 and the loop never runs; brute   |
 * |                         |                              |          | fires once and empties.                                |
 * | All balloons identical  | [[2,3],[2,3],[2,3]]          | 1        | One arrow at 3; every later xstart=2 <= 3, no new arrow|
 * | All fully disjoint      | [[1,2],[3,4],[5,6]]          | 3        | Each xstart exceeds the previous arrowPos, forcing a   |
 * |                         |                              |          | fresh arrow each time.                                 |
 * | Touching endpoints      | [[1,2],[2,3]]                | 1        | Shared point 2 is pierced; 2 > 2 is false, so no second|
 * |                         |                              |          | arrow (inclusive overlap).                             |
 * | Full int-range endpoints| [[-2147483648, 2147483647]]  | 1        | Integer.compare (and long arrowPos) avoid the          |
 * |                         |                              |          | a[1]-b[1] overflow a naive comparator would hit.       |
 * | Nested intervals        | [[1,10],[2,3],[4,5]]         | 2        | Sorted by end: [2,3],[4,5],[1,10]; arrow at 3 bursts   |
 * |                         |                              |          | [2,3] and [1,10], arrow at 5 bursts [4,5].             |
 *
 * ============================================================
 * 9. APPROACH RISK MITIGATION
 * ============================================================
 * | Approach                       | Risk                                     | Mitigation                                        |
 * |--------------------------------|------------------------------------------|---------------------------------------------------|
 * | Brute force - min-end selection| O(n^2) times out at n = 10^5; also       | Use it only to reason about correctness on small  |
 * |                                | Integer.MAX_VALUE as a real endpoint can | inputs; initialize the min-end sentinel as        |
 * |                                | collide with an int sentinel when finding| long minEnd = Long.MAX_VALUE so a genuine         |
 * |                                | the min end.                             | 2^31 - 1 endpoint is never mistaken for "unset".  |
 * | Sort by end + greedy sweep     | A comparator (a,b) -> a[1] - b[1]        | Sort with Integer.compare(a[1], b[1]); keep       |
 * |                                | overflows for full-range endpoints and   | arrowPos as long and fire a new arrow only when   |
 * |                                | mis-sorts; using < instead of the correct| points[i][0] > arrowPos (strict), preserving      |
 * |                                | overlap logic over-counts on touching.   | inclusive touch-bursting.                         |
 *
 * ============================================================
 * 10. FINAL SUMMARY
 * ============================================================
 * | Approach                       | Time       | Space    | Code Complexity | Recommended?                                   |
 * |--------------------------------|------------|----------|-----------------|------------------------------------------------|
 * | Brute force - min-end selection| O(n^2)     | O(n)     | Low-moderate    | NO - times out at scale; teaching aid only     |
 * | Sort by end + greedy sweep     | O(n log n) | O(log n) | Low             | YES (best) - best on both time and space; the  |
 * |                                |            |          |                 | production answer                              |
 *
 * Recommended Approach: Sort by end + greedy sweep - it dominates the brute force
 * on both axes with no trade-off, so there's never a reason to pick the O(n^2)
 * version in practice.
 *
 * What to Remember: This is the canonical "minimum points to stab all intervals"
 * greedy - sort intervals by their RIGHT endpoint, fire an arrow at the current
 * end, and only spend a new arrow when the next interval starts strictly beyond
 * that position. Guard the sort comparator with Integer.compare (never
 * a[1]-b[1]) because the endpoints span the full int range, and remember that
 * touching endpoints share a stab point, so the "need a new arrow" test is
 * strict >.
 */
// @formatter:on
