package Array;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public static void main(String[] args) {
        SpiralMatrix spiralMatrix = new SpiralMatrix();
        System.out.println("SpiralMatrix : "
                + spiralMatrix.spiralOrderBoundaryShrinking(new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } }));// [1,2,3,6,9,8,7,4,5]
        System.out.println("SpiralMatrix : "
                + spiralMatrix.spiralOrderBoundaryShrinking(
                        new int[][] { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 } }));// [1,2,3,4,8,12,11,10,9,5,6,7]
        System.out.println("-------------------------");
        System.out.println("SpiralMatrix : "
                + spiralMatrix.spiralOrderDirectionSimVisisted(new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } }));// [1,2,3,6,9,8,7,4,5]
        System.out.println("SpiralMatrix : "
                + spiralMatrix.spiralOrderDirectionSimVisisted(
                        new int[][] { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 } }));// [1,2,3,4,8,12,11,10,9,5,6,7]
    }

    // @formatter:off
    /*
     * https://leetcode.com/problems/spiral-matrix/description/
     * 
     * Given an m x n matrix, return all elements of the matrix in spiral order.
     * 
     * 
     * 
     * Example 1:
     * 
     * 
     * Input:
     * int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
     * 
     * Output: [1,2,3,6,9,8,7,4,5]
     * Example 2:
     * 
     * 
     * Input:
     * int[][] matrix = new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
     * 
     * Output: [1,2,3,4,8,12,11,10,9,5,6,7]
     * 
     * 
     * Constraints:
     * 
     * m == matrix.length
     * n == matrix[i].length
     * 1 <= m, n <= 10
     * -100 <= matrix[i][j] <= 100
     */
    // @formatter:on

    // @formatter:off
    /**
     * 
     * | Approach            | Time   | Space  | Code Complexity        | Recommended?                             |
     * |---------------------|--------|--------|------------------------|------------------------------------------|
     * | Boundary Shrinking  | O(m*n) | O(1)   | Moderate - 4 strokes   | ✅✅ best - optimal both axes, no       |
     * |                     |        |        | + two guards           | input mutation                           |
     * 
     * @param matrix
     * @return
     */
    // @formatter:on
    public List<Integer> spiralOrderBoundaryShrinking(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return result;

        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int col = left; col <= right; col++) {
                result.add(matrix[top][col]);
            }
            top++;
            for (int row = top; row <= bottom; row++) {
                result.add(matrix[row][right]);
            }
            right--;
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result.add(matrix[bottom][col]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result.add(matrix[row][left]);
                }
                left++;
            }
        }
        return result;
    }

    // @formatter:off
    /**
     * 
     * | Approach            | Time   | Space  | Code Complexity        | Recommended?                             |
     * |---------------------|--------|--------|------------------------|------------------------------------------|
     * | Direction Sim +     | O(m*n) | O(m*n) | Low - one loop, easy   | ✅ acceptable - clean and reusable,      |
     * | Visited             |        |        | to reason about        | but pays an O(m*n) grid                  |
     * 
     * @param matrix
     * @return
     */
    // @formatter:on
    public List<Integer> spiralOrderDirectionSimVisisted(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return result;

        int rows = matrix.length, cols = matrix[0].length;
        boolean[][] seen = new boolean[rows][cols];
        int[] dRow = new int[] { 0, 1, 0, -1 };
        int[] dCol = new int[] { 1, 0, -1, 0 };

        int row = 0, col = 0, dir = 0;
        for (int i = 0; i < rows * cols; i++) {
            result.add(matrix[row][col]);
            seen[row][col] = true;

            int nextRow = row + dRow[dir];
            int nextCol = col + dCol[dir];
            boolean offGrid = nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols;

            if (offGrid || seen[nextRow][nextCol]) {
                dir = (dir + 1) % 4;
                nextRow = row + dRow[dir];
                nextCol = col + dCol[dir];
            }
            row = nextRow;
            col = nextCol;
        }
        return result;
    }
}

// @formatter:off
/*
 * ============================================================
 * SPIRAL MATRIX - DEEP DIVE EXPLANATION
 * ============================================================
 * LeetCode #54  |  Difficulty: Medium
 *
 * ============================================================
 * 1. PROBLEM STATEMENT
 * ============================================================
 * ------------------------------------------------------------
 * What is the Problem?
 * ------------------------------------------------------------
 * Given a 2D matrix, "unroll" it into a single list by walking
 * the elements in a clockwise spiral - start at the top-left,
 * go across the top row, down the right side, back across the
 * bottom, up the left side, then spiral inward and repeat until
 * every cell has been visited exactly once.
 *
 * ------------------------------------------------------------
 * Input Format
 * ------------------------------------------------------------
 * A single 2D array int[][] matrix of dimensions m x n
 * (m rows, n columns). Cell values are ordinary integers.
 *
 * ------------------------------------------------------------
 * Output Format
 * ------------------------------------------------------------
 * A List<Integer> containing all m*n elements in the order they
 * are encountered along the spiral.
 *
 * ------------------------------------------------------------
 * Constraints
 * ------------------------------------------------------------
 *   m == matrix.length, n == matrix[0].length
 *   1 <= m, n <= 10
 *   -100 <= matrix[i][j] <= 100
 * The matrix is never empty, but it can be a single row, a
 * single column, or non-square (wide or tall) - those are the
 * cases that break naive code.
 *
 * ------------------------------------------------------------
 * What Exactly Needs to Be Computed?
 * ------------------------------------------------------------
 * The traversal ORDER, not any transformation of the values.
 * Every one of the m*n cells appears exactly once, sequenced by
 * a clockwise inward spiral beginning at matrix[0][0].
 *
 * ------------------------------------------------------------
 * Quick Example
 * ------------------------------------------------------------
 *   matrix = [[1, 2, 3],
 *             [4, 5, 6],
 *             [7, 8, 9]]
 *   output = [1, 2, 3, 6, 9, 8, 7, 4, 5]
 * Read top row L->R (1,2,3), right column T->B (6,9), bottom row
 * R->L (8,7), left column B->T (4), then the lone inner cell (5).
 *
 * ============================================================
 * 2. INTUITION
 * ============================================================
 * ------------------------------------------------------------
 * Core Idea in Simple Terms
 * ------------------------------------------------------------
 * Peeling an onion, one layer at a time. The outermost ring is
 * a closed loop you can trace in four straight strokes - right,
 * down, left, up. Once that ring is consumed, throw it away and
 * the remaining sub-matrix is a smaller version of the same
 * problem. Repeat until nothing is left.
 *
 * ------------------------------------------------------------
 * How a Human Reasons About It
 * ------------------------------------------------------------
 *   1. Put a finger on the top-left cell.
 *   2. Slide RIGHT until you hit the last unvisited column.
 *   3. Turn and slide DOWN until you hit the last unvisited row.
 *   4. Turn and slide LEFT until you hit the left wall.
 *   5. Turn and slide UP - but stop one short, the start cell is
 *      already taken.
 *   6. You are now one ring deeper; all walls moved inward by
 *      one. Go back to step 2.
 *   7. Stop when the walls cross - no interior left.
 * The whole trick is bookkeeping: knowing where the four walls
 * are, and moving each inward after finishing its stroke.
 *
 * ------------------------------------------------------------
 * What Makes This Tricky?
 * ------------------------------------------------------------
 * | Challenge              | Why it's tricky                    |
 * |------------------------|------------------------------------|
 * | Non-square matrices    | A wide/tall matrix finishes with a |
 * |                        | straight line, not a ring. Without |
 * |                        | guards you traverse it twice.      |
 * | Knowing when to stop   | Loop can end mid-ring. Need BOTH    |
 * |                        | top<=bottom AND left<=right, plus a |
 * |                        | second inner check before left/up. |
 * | Single row / column    | Degenerate rings where two of the  |
 * |                        | four strokes must be skipped.      |
 * | Off-by-one on the turn | top must advance BEFORE the down    |
 * |                        | stroke, or a corner is counted 2x. |
 *
 * ============================================================
 * 3. APPROACH OVERVIEW
 * ============================================================
 * | # | Approach          | Key Idea                  | Best Used When            | Time     | Space          |
 * |---|-------------------|---------------------------|---------------------------|----------|----------------|
 * | 1 | Boundary Shrinking| Track top/bottom/left/    | Default; no extra memory, | O(m*n) ✅ | O(1) ✅         |
 * |   |                   | right walls; 4 strokes    | no input mutation         |          | space-optimal  |
 * |   |                   | per ring, walls move in   |                           |          |                |
 * | 2 | Direction Sim +   | "Walk a robot": move in   | Reusable grid-walking     | O(m*n)   | O(m*n)         |
 * |   | Visited           | heading, turn right when  | template for other        |          |                |
 * |   |                   | next cell off-grid/seen   | spiral/robot problems     |          |                |
 *
 * Both approaches are linear in the number of cells - that is
 * optimal, since every element must be emitted at least once.
 * They differ only on space: Approach 1 needs a handful of int
 * counters (O(1)); Approach 2 keeps a full boolean[m][n] visited
 * grid (O(m*n)). Because they tie on time and architecture but
 * Approach 1 is strictly better on memory, they are SEPARATE
 * approaches. Approach 1 is the overall optimal - same time,
 * less space, never touches the input. Prefer Approach 2 only
 * when you want the reusable turn-when-blocked pattern, or the
 * boundary indices feel error-prone under interview pressure.
 *
 * ============================================================
 * 4. DETAILED SOLUTIONS IN JAVA
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1: Boundary Shrinking
 * ------------------------------------------------------------
 * Algorithm:
 *   1. Empty guard (defensive; LeetCode guarantees non-empty).
 *   2. Init walls: top=0, bottom=m-1, left=0, right=n-1.
 *   3. While top<=bottom AND left<=right:
 *        a. Stroke right: emit matrix[top][left..right]; top++.
 *        b. Stroke down:  emit matrix[top..bottom][right]; right--.
 *        c. If top<=bottom - stroke left:
 *             emit matrix[bottom][right..left]; bottom--.
 *        d. If left<=right - stroke up:
 *             emit matrix[bottom..top][left]; left++.
 *   4. Return the accumulated list.
 * The two inner if-guards (c,d) make single-row and single-
 * column final rings safe.
 *
 *    import java.util.*;
 *
 *    public class SpiralMatrixBoundary {
 *        public static List<Integer> spiralOrder(int[][] matrix) {
 *            List<Integer> result = new ArrayList<>();
 *            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
 *                return result;
 *            }
 *
 *            int top = 0, bottom = matrix.length - 1;
 *            int left = 0, right = matrix[0].length - 1;
 *
 *            while (top <= bottom && left <= right) {
 *                // Stroke 1: top row, left -> right
 *                for (int col = left; col <= right; col++) {
 *                    result.add(matrix[top][col]);
 *                }
 *                top++;
 *
 *                // Stroke 2: right column, top -> bottom
 *                for (int row = top; row <= bottom; row++) {
 *                    result.add(matrix[row][right]);
 *                }
 *                right--;
 *
 *                // Stroke 3: bottom row, right -> left (only if a row remains)
 *                if (top <= bottom) {
 *                    for (int col = right; col >= left; col--) {
 *                        result.add(matrix[bottom][col]);
 *                    }
 *                    bottom--;
 *                }
 *
 *                // Stroke 4: left column, bottom -> top (only if a column remains)
 *                if (left <= right) {
 *                    for (int row = bottom; row >= top; row--) {
 *                        result.add(matrix[row][left]);
 *                    }
 *                    left++;
 *                }
 *            }
 *            return result;
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] matrix = {
 *                {1, 2, 3, 4},
 *                {5, 6, 7, 8},
 *                {9, 10, 11, 12}
 *            };
 *            System.out.println(spiralOrder(matrix));
 *            // Expected: [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
 *        }
 *    }
 *
 * Why the guards matter: after strokes 1 and 2, both top and
 * right have already moved. For a matrix collapsed to one row,
 * top<=bottom is still true entering the loop, stroke 1 emits
 * the row, top++ makes top>bottom, and the guard on stroke 3
 * correctly prevents re-emitting the same row backwards.
 *
 * ------------------------------------------------------------
 * Approach 2: Direction Simulation + Visited
 * ------------------------------------------------------------
 * Algorithm:
 *   1. Create boolean[m][n] seen, all false.
 *   2. Headings clockwise: right(0,+1), down(+1,0), left(0,-1),
 *      up(-1,0). Start (r,c)=(0,0), heading d=0.
 *   3. Repeat exactly m*n times:
 *        a. Emit matrix[r][c]; mark seen[r][c]=true.
 *        b. Compute next cell (nr,nc) in current heading.
 *        c. If (nr,nc) off-grid OR seen: d=(d+1)%4; recompute.
 *        d. Advance: r=nr, c=nc.
 *   4. Return the list.
 *
 *    import java.util.*;
 *
 *    public class SpiralMatrixSimulation {
 *        public static List<Integer> spiralOrder(int[][] matrix) {
 *            List<Integer> result = new ArrayList<>();
 *            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
 *                return result;
 *            }
 *
 *            int rows = matrix.length, cols = matrix[0].length;
 *            boolean[][] seen = new boolean[rows][cols];
 *
 *            // Clockwise headings: right, down, left, up
 *            int[] dRow = {0, 1, 0, -1};
 *            int[] dCol = {1, 0, -1, 0};
 *
 *            int row = 0, col = 0, dir = 0;
 *            for (int i = 0; i < rows * cols; i++) {
 *                result.add(matrix[row][col]);
 *                seen[row][col] = true;
 *
 *                int nextRow = row + dRow[dir];
 *                int nextCol = col + dCol[dir];
 *
 *                boolean offGrid = nextRow < 0 || nextRow >= rows
 *                               || nextCol < 0 || nextCol >= cols;
 *                if (offGrid || seen[nextRow][nextCol]) {
 *                    dir = (dir + 1) % 4;              // turn right
 *                    nextRow = row + dRow[dir];
 *                    nextCol = col + dCol[dir];
 *                }
 *                row = nextRow;
 *                col = nextCol;
 *            }
 *            return result;
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] matrix = {
 *                {1, 2, 3, 4},
 *                {5, 6, 7, 8},
 *                {9, 10, 11, 12}
 *            };
 *            System.out.println(spiralOrder(matrix));
 *            // Expected: [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
 *        }
 *    }
 *
 * Why (dir + 1) % 4 gives a right turn: the heading arrays are
 * laid out in clockwise order, so advancing the index by one and
 * wrapping is exactly a 90-degree clockwise rotation. The loop
 * runs a fixed m*n times because we know every cell is visited
 * once - no separate termination test is needed.
 *
 * ============================================================
 * 5. TIME & SPACE COMPLEXITY
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1: Boundary Shrinking
 * ------------------------------------------------------------
 * Time - O(m*n). Each result.add(...) runs once per cell; every
 *   cell is added exactly once across all strokes of all rings.
 *   The four inner for-loops collectively iterate m*n times
 *   total, not per ring. Summing perimeters of all concentric
 *   rings equals the total area m*n.
 * Space - O(1) auxiliary. Only counters top/bottom/left/right/
 *   row/col stored - constant regardless of size. (The result
 *   list of size m*n is required output, not auxiliary.)
 * Numeric: 10x10 -> 100 adds + a few comparisons per ring ~ 120
 *   ops. 10x1 (single column) -> 10 adds, one downward stroke.
 *
 * ------------------------------------------------------------
 * Approach 2: Direction Simulation + Visited
 * ------------------------------------------------------------
 * Time - O(m*n). The single loop runs exactly m*n iterations;
 *   each does O(1) work (one emit, one mark, at most one turn).
 * Space - O(m*n). The seen grid holds one boolean per cell.
 *   Heading arrays are O(1).
 * Numeric: 10x10 -> 100 iterations + a 100-cell boolean grid.
 *   3x4 -> 12 iterations, 12-boolean grid.
 *
 * Both are asymptotically time-optimal (cannot emit m*n values
 * in fewer than m*n steps). The separation is purely the
 * O(m*n) visited grid that Approach 2 pays and Approach 1 avoids.
 *
 * ============================================================
 * 6. COMPLEXITY COMPARISON GRAPH
 * ============================================================
 * Here N is the total number of elements (N = m*n). Both
 * approaches are linear in time - their curves coincide - so the
 * meaningful difference shows up on the space graph.
 *
 * TIME - Size of input data (N = m*n)  vs  Time to complete
 * time |
 *      |                                        // Boundary   O(N)  Good  ✅ optimal
 *      |                                     //     Simulation O(N)  Good
 *      |                                _/‾    (both curves coincide - same class)
 *      |                           _/‾
 *      |                      _/‾‾
 *      |                 _/‾‾
 *      |            _/‾‾
 *      |       _/‾‾
 *      |  _/‾‾
 *      |/‾
 *      +----------------------------------------> N
 *        small                              large
 *
 * SPACE - Size of input data (N = m*n)  vs  Memory used
 *  mem |                                      / Simulation  O(N)  Good
 *      |                                   /
 *      |                                /
 *      |                             /
 *      |                          /
 *      |                       /
 *      |                    /
 *      |                 /
 *      |              /
 *      |           /
 *      |/________________________________________ Boundary  O(1)  Excellent  ✅ optimal
 *      +----------------------------------------> N
 *        small                              large
 *
 * On time, both approaches are O(N) and tie - Boundary is tagged
 * ✅ optimal as the reference (no allocation overhead). On space,
 * Boundary's flat O(1) line is ✅ optimal, while Simulation grows
 * linearly because of the visited grid - that is the trade-off.
 *
 * ============================================================
 * 7. COMPLETE WORKED EXAMPLES
 * ============================================================
 * Both traces use the wide matrix:
 *   [[ 1,  2,  3,  4],
 *    [ 5,  6,  7,  8],
 *    [ 9, 10, 11, 12]]   (m=3, n=4)
 * Expected: [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
 *
 * ------------------------------------------------------------
 * Approach 1 trace - walls top/bottom/left/right
 * ------------------------------------------------------------
 * | Step | Walls(t,b,l,r) | Stroke              | Emitted   | Move      |
 * |------|----------------|---------------------|-----------|-----------|
 * | Start| 0,2,0,3        | -                   | -         | -         |
 * | 1    | 0,2,0,3        | right (row 0)       | 1,2,3,4   | top->1    |
 * | 2    | 1,2,0,3        | down (col 3)        | 8,12      | right->2  |
 * | 3    | 1,2,0,2        | left (row 2) t<=b ✓ | 11,10,9   | bottom->1 |
 * | 4    | 1,1,0,2        | up (col 0) l<=r ✓   | 5         | left->1   |
 * | 5    | 1,1,1,2        | right (row 1)       | 6,7       | top->2    |
 * | 6    | 2,1,1,2        | down: t(2)>b(1) empty| -        | right->1  |
 * | -    | 2,1,1,1        | guard t<=b fails    | skip left | -         |
 * | -    | 2,1,1,1        | guard l<=r fails    | skip up   | -         |
 * | test | 2,1,...        | t(2)<=b(1)? no -> exit| -        | -         |
 * Concatenated: [1,2,3,4,8,12,11,10,9,5,6,7]  MATCH
 *
 * ------------------------------------------------------------
 * Approach 2 trace - robot (row,col,dir)
 * ------------------------------------------------------------
 * Headings: 0=right, 1=down, 2=left, 3=up. Turn when next cell
 * is off-grid or already seen.
 * | i  | (r,c) d  | emit | next in dir     | blocked | new dir | move to |
 * |----|----------|------|-----------------|---------|---------|---------|
 * | 0  | (0,0) d0 | 1    | (0,1) ok        | no      | 0       | (0,1)   |
 * | 1  | (0,1) d0 | 2    | (0,2) ok        | no      | 0       | (0,2)   |
 * | 2  | (0,2) d0 | 3    | (0,3) ok        | no      | 0       | (0,3)   |
 * | 3  | (0,3) d0 | 4    | (0,4) off-grid  | yes     | 1       | (1,3)   |
 * | 4  | (1,3) d1 | 8    | (2,3) ok        | no      | 1       | (2,3)   |
 * | 5  | (2,3) d1 | 12   | (3,3) off-grid  | yes     | 2       | (2,2)   |
 * | 6  | (2,2) d2 | 11   | (2,1) ok        | no      | 2       | (2,1)   |
 * | 7  | (2,1) d2 | 10   | (2,0) ok        | no      | 2       | (2,0)   |
 * | 8  | (2,0) d2 | 9    | (2,-1) off-grid | yes     | 3       | (1,0)   |
 * | 9  | (1,0) d3 | 5    | (0,0) seen      | yes     | 0       | (1,1)   |
 * | 10 | (1,1) d0 | 6    | (1,2) ok        | no      | 0       | (1,2)   |
 * | 11 | (1,2) d0 | 7    | loop ends i=12  | -       | -       | -       |
 * Emitted: [1,2,3,4,8,12,11,10,9,5,6,7]  MATCH - identical.
 *
 * ============================================================
 * 8. EDGE CASES
 * ============================================================
 * | Edge Case        | Input                       | Expected             | How Handled                             |
 * |------------------|-----------------------------|----------------------|-----------------------------------------|
 * | Single element   | [[7]]                       | [7]                  | Loop once; guards prevent re-reads.     |
 * | Single row       | [[1,2,3,4,5]]               | [1,2,3,4,5]          | Stroke 1 emits row; top++ ends it.      |
 * | Single column    | [[1],[2],[3]]               | [1,2,3]              | Strokes 1-2 emit; guards skip left/up.  |
 * | Square (odd)     | [[1,2,3],[4,5,6],[7,8,9]]   | [1,2,3,6,9,8,7,4,5]  | Center cell 5 emitted by inner 1x1 ring.|
 * | Wide non-square  | 3x4 above                   | [1,2,3,4,8,12,...,7] | Inner guard stops double-count of row.  |
 * | 2x2              | [[1,2],[3,4]]               | [1,2,4,3]            | One ring, all four strokes fire once.   |
 * (All six verified by execution - every match=true.)
 *
 * ============================================================
 * 9. APPROACH RISK MITIGATION
 * ============================================================
 * | Approach            | Risk                             | Mitigation                                   |
 * |---------------------|----------------------------------|----------------------------------------------|
 * | Boundary Shrinking  | Double-counting the final row/   | Keep both inner guards - if(top<=bottom)     |
 * |                     | column on non-square matrices    | before left stroke and if(left<=right)       |
 * |                     | when spiral ends in a straight   | before up stroke; never drop them for        |
 * |                     | stroke                           | "clean square" code.                         |
 * | Direction Sim +     | Extra O(m*n) memory, and         | Use a dedicated boolean[][] rather than      |
 * | Visited             | mutating input if you mark cells | overwriting matrix; if O(1) space is         |
 * |                     | in place to save space           | required, switch to Approach 1 instead of an |
 * |                     |                                  | in-place sentinel that assumes a value range.|
 *
 * ============================================================
 * 10. FINAL SUMMARY
 * ============================================================
 * | Approach            | Time   | Space  | Code Complexity        | Recommended?                          |
 * |---------------------|--------|--------|------------------------|---------------------------------------|
 * | Boundary Shrinking  | O(m*n) | O(1)   | Moderate - 4 strokes   | ✅✅ best - optimal both axes, no       |
 * |                     |        |        | + two guards           | input mutation                        |
 * | Direction Sim +     | O(m*n) | O(m*n) | Low - one loop, easy   | ✅ acceptable - clean and reusable,    |
 * | Visited             |        |        | to reason about        | but pays an O(m*n) grid               |
 *
 * Recommended Approach: Boundary Shrinking - same linear time as
 * simulation but O(1) space and no auxiliary grid. Reach for
 * Simulation only when you specifically want the reusable
 * turn-when-blocked robot template.
 *
 * What to Remember: Spiral traversal = peel concentric rings.
 * Hold four walls (top/bottom/left/right), do the four strokes
 * right->down->left->up, and move each wall inward after its
 * stroke. The one bug everyone hits is non-square matrices ending
 * in a straight line - the two inner guards (top<=bottom before
 * going left, left<=right before going up) are non-negotiable.
 */
// @formatter:on
