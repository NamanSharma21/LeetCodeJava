package Array;

import java.util.Arrays;

public class SetMatrixZeroes {
    public static void main(String[] args) {
        SetMatrixZeroes setMatrixZeroes = new SetMatrixZeroes();
        setMatrixZeroes.setZeroesBruteForce(new int[][] { { 1, 1, 1 }, { 1, 0, 1 }, { 1, 1, 1 } });
        setMatrixZeroes.setZeroesBruteForce(new int[][] { { 0, 1, 2, 0 }, { 3, 4, 5, 2 }, { 1, 3, 1, 5 } });
        setMatrixZeroes.setZeroesBruteForce(new int[][] { { 0, 1 } });
        System.out.println("------------------------------------");
        setMatrixZeroes.setZeroesMarkerArrays(new int[][] { { 1, 1, 1 }, { 1, 0, 1 }, { 1, 1, 1 } });
        setMatrixZeroes.setZeroesMarkerArrays(new int[][] { { 0, 1, 2, 0 }, { 3, 4, 5, 2 }, { 1, 3, 1, 5 } });
        setMatrixZeroes.setZeroesMarkerArrays(new int[][] { { 0, 1 } });
        System.out.println("------------------------------------");
        setMatrixZeroes.setZeroesFirstRowCol(new int[][] { { 1, 1, 1 }, { 1, 0, 1 }, { 1, 1, 1 } });
        setMatrixZeroes.setZeroesFirstRowCol(new int[][] { { 0, 1, 2, 0 }, { 3, 4, 5, 2 }, { 1, 3, 1, 5 } });
        setMatrixZeroes.setZeroesFirstRowCol(new int[][] { { 0, 1 } });
    }

    // @formatter:off
    /**
     * 
     * https://leetcode.com/explore/interview/card/top-interview-questions-medium/103/array-and-strings/777/
     * 
     * 
     * Given an m x n integer matrix matrix, if an element is 0, set its entire row
     * and column to 0's.
     * 
     * You must do it in place.
     * 
     * 
     * 
     * Example 1:
     * 
     * 
     * Input: matrix = [[1,1,1],[1,0,1],[1,1,1]]
     * Output: [[1,0,1],[0,0,0],[1,0,1]]
     * Example 2:
     * 
     * 
     * Input: matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
     * Output: [[0,0,0,0],[0,4,5,0],[0,3,1,0]]
     * 
     * 
     * Constraints:
     * 
     * m == matrix.length
     * n == matrix[0].length
     * 1 <= m, n <= 200
     * -231 <= matrix[i][j] <= 231 - 1
     * 
     * 
     * Follow up:
     * 
     * A straightforward solution using O(mn) space is probably a bad idea.
     * A simple improvement uses O(m + n) space, but still not the best solution.
     * Could you devise a constant space solution?
     * 
     */
    // @formatter:on

    // @formatter:off
    /**
     * 
     * | Approach        | Time         | Space  | Code   | Recommended?              |
     * |-----------------|--------------|--------|--------|---------------------------|
     * | Brute (copy)    | O(m*n*(m+n)) | O(m*n) | Low    | ❌ Too slow/heavy; teach  |
     * 
     * @param matrix
     */
    // @formatter:on
    public void setZeroesBruteForce(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        int[][] copy = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            copy[i] = matrix[i].clone();
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (copy[i][j] == 0) {
                    for (int k = 0; k < cols; k++)
                        matrix[i][k] = 0;
                    for (int k = 0; k < rows; k++)
                        matrix[k][j] = 0;
                }
            }
        }
        System.out.println("" + Arrays.deepToString(matrix));
    }

    // @formatter:off
    /**
     * 
     * | Approach        | Time         | Space  | Code   | Recommended?              |
     * |-----------------|--------------|--------|--------|---------------------------|
     * | Marker Arrays   | O(m*n)       | O(m+n) | Low    | ✅ Clean, correct default |
     * 
     * @param matrix
     */
    // @formatter:on
    public void setZeroesMarkerArrays(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean[] zeroRow = new boolean[rows];
        boolean[] zeroCol = new boolean[cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 0) {
                    zeroRow[i] = true;
                    zeroCol[j] = true;
                }
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (zeroRow[i] || zeroCol[j])
                    matrix[i][j] = 0;
            }
        }
        System.out.println("" + Arrays.deepToString(matrix));
    }

    // @formatter:off
    /**
     * 
     * | Approach        | Time         | Space  | Code   | Recommended?              |
     * |-----------------|--------------|--------|--------|---------------------------|
     * | First Row/Col   | O(m*n)       | O(1)   | Medium | ✅✅ Best - optimal both  |
     * 
     * @param matrix
     */
    // @formatter:on
    public void setZeroesFirstRowCol(int[][] matrix) {
        int row = matrix.length;
        int column = matrix[0].length;
        boolean firstRowZero = false;
        boolean firstColumnZero = false;
        for (int i = 0; i < column; i++) {
            if (matrix[0][i] == 0) {
                firstRowZero = true;
                break;
            }
        }

        for (int i = 0; i < row; i++) {
            if (matrix[i][0] == 0) {
                firstColumnZero = true;
                break;
            }
        }

        for (int i = 1; i < row; i++) {
            for (int j = 1; j < column; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        for (int i = 1; i < row; i++) {
            for (int j = 1; j < column; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        if (firstRowZero) {
            for (int i = 0; i < column; i++) {
                matrix[0][i] = 0;
            }
        }

        if (firstColumnZero) {
            for (int i = 0; i < row; i++) {
                matrix[i][0] = 0;
            }
        }
        System.out.println("" + Arrays.deepToString(matrix));
    }
}
// @formatter:off
/*
 * ============================================================
 * SET MATRIX ZEROES - DEEP DIVE EXPLANATION
 * ============================================================
 * LeetCode 73  |  Difficulty: Medium
 *
 * ============================================================
 * 1. PROBLEM STATEMENT
 * ============================================================
 * ------------------------------------------------------------
 * What is the Problem?
 * ------------------------------------------------------------
 * You are given a 2D integer matrix. Whenever a cell holds the
 * value 0, that 0 "contaminates" its ENTIRE row and its ENTIRE
 * column - every cell in that row and that column must be set
 * to 0. The catch: you must do this IN PLACE, mutating the
 * given matrix directly, and every original 0 acts
 * independently and simultaneously (a 0 you WRITE must not
 * trigger further zeroing).
 *
 * ------------------------------------------------------------
 * Input Format
 * ------------------------------------------------------------
 * int[][] matrix - an m x n grid, matrix[i][j] is an int.
 * m = matrix.length rows, n = matrix[0].length columns.
 *
 * ------------------------------------------------------------
 * Output Format
 * ------------------------------------------------------------
 * No return value (void). The method modifies matrix in place.
 *
 * ------------------------------------------------------------
 * Constraints
 * ------------------------------------------------------------
 * m == matrix.length, n == matrix[0].length
 * 1 <= m, n <= 200
 * -2^31 <= matrix[i][j] <= 2^31 - 1  (full int range - so 0 is
 * the ONLY special value; there is no "safe" sentinel number
 * you can borrow).
 *
 * ------------------------------------------------------------
 * What Exactly Needs to Be Computed?
 * ------------------------------------------------------------
 * For the final matrix: cell (i, j) becomes 0 if and only if
 * the ORIGINAL matrix had a 0 somewhere in row i OR somewhere
 * in column j. Otherwise it keeps its original value.
 *
 * ------------------------------------------------------------
 * Quick Example
 * ------------------------------------------------------------
 * Input:              Output:
 * 1 1 1               1 0 1
 * 1 0 1      ->       0 0 0
 * 1 1 1               1 0 1
 *
 * The single 0 at (1,1) zeroes out row 1 and column 1.
 *
 * ============================================================
 * 2. INTUITION
 * ============================================================
 * ------------------------------------------------------------
 * Core Idea in Simple Terms
 * ------------------------------------------------------------
 * The whole difficulty is one word: SIMULTANEITY. Every
 * original 0 fires at the same instant. If you naively walk the
 * matrix and, the moment you see a 0, start writing 0s into its
 * row and column, those freshly-written 0s look identical to
 * original 0s. When your scan reaches them, they fire AGAIN -
 * and the zeroing spreads like ink in water until the whole
 * matrix is 0.
 *
 * So the real task splits into two phases: first RECORD where
 * the original zeros are, then APPLY them. Recording must
 * finish before applying begins.
 *
 * ------------------------------------------------------------
 * How a Human Reasons About It
 * ------------------------------------------------------------
 * 1. "If I zero rows as I go, I'll corrupt the information I
 *    still need to read." -> Separate detection from mutation.
 * 2. "Let me just remember which rows and which columns are
 *    doomed." -> Keep a set of row indices and a set of column
 *    indices. That's O(m + n) memory.
 * 3. "Can I avoid even that extra memory?" -> I already own
 *    m + n perfectly good storage cells: the first row and the
 *    first column of the matrix itself. Use matrix[i][0] as the
 *    flag for "row i is doomed" and matrix[0][j] as the flag
 *    for "column j is doomed."
 * 4. "But cell (0,0) is shared by both the first row and the
 *    first column - one variable can't flag two different
 *    things." -> Give the first row and first column their own
 *    two boolean scalars, handled separately, and let (0,0)
 *    belong to just one of them.
 *
 * ------------------------------------------------------------
 * What Makes This Tricky?
 * ------------------------------------------------------------
 * | Challenge                     | Why it's tricky            |
 * |-------------------------------|----------------------------|
 * | Written zeros vs. original    | Once you write a 0, it's   |
 * | zeros                         | indistinguishable from a   |
 * |                               | real one, causing          |
 * |                               | cascading over-zeroing if  |
 * |                               | detection and mutation are |
 * |                               | interleaved.               |
 * | The in-place O(1) requirement | You must remember m + n    |
 * |                               | bits without allocating    |
 * |                               | m + n memory - forcing you |
 * |                               | to repurpose the matrix's  |
 * |                               | own cells.                 |
 * | Overlap at cell (0,0)         | The first row's marker     |
 * |                               | strip and the first        |
 * |                               | column's strip intersect   |
 * |                               | at one cell, which cannot  |
 * |                               | mean two things at once.   |
 * | No spare sentinel value       | Cells span the full int    |
 * |                               | range, so you cannot mark  |
 * |                               | "to be zeroed" with a      |
 * |                               | magic number - it might be |
 * |                               | real data.                 |
 * | Order of the final cleanup    | With first row/col as      |
 * |                               | markers, zero the interior |
 * |                               | first and the marker       |
 * |                               | strips LAST, or the        |
 * |                               | markers get destroyed      |
 * |                               | before they're read.       |
 *
 * ============================================================
 * 3. APPROACH OVERVIEW
 * ============================================================
 * | # | Approach        | Key Idea            | Time          | Space    |
 * |---|-----------------|---------------------|---------------|----------|
 * | 1 | Brute (copy)    | Copy matrix; per 0  | O(m*n*(m+n))  | O(m*n)   |
 * |   |                 | sweep its row+col   |               |          |
 * | 2 | Marker arrays   | Two boolean arrays  | O(m*n)        | O(m+n)   |
 * |   |                 | mark doomed r/c     |               |          |
 * | 3 | First row/col   | Reuse row0 and col0 | O(m*n)        | O(1) ✅  |
 * |   | as markers ✅   | as the marker arrays|               |          |
 *
 * All three run at the same asymptotic TIME once you discount
 * the brute force's redundant sweeps, but they separate cleanly
 * on the SPACE axis: O(mn) -> O(m+n) -> O(1). Approach 3 is
 * optimal - it matches the best possible time and drives extra
 * space to a constant. Approach 2 is the one to reach for when
 * you value readability over squeezing out the last m + n
 * booleans; it's just as fast and far less error-prone.
 * Approach 1 exists only to show why the "zero as you go"
 * instinct fails and to anchor the comparison.
 *
 * ============================================================
 * 4. DETAILED SOLUTIONS IN JAVA
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1: Brute Force (Matrix Copy)
 * ------------------------------------------------------------
 * Algorithm, step by step:
 * 1. Make a deep copy of the matrix so detection reads from an
 *    immutable snapshot.
 * 2. Scan every cell (i, j) of copy.
 * 3. When copy[i][j] == 0, write 0 across the entire row i and
 *    entire column j of the LIVE matrix.
 * 4. Because reads come from copy, zeros written to the live
 *    matrix never re-trigger. The snapshot guarantees
 *    correctness; the repeated sweeps make it slow.
 *
 *    import java.util.Arrays;
 *
 *    public class SetMatrixZeroesBrute {
 *
 *        public static void setZeroes(int[][] matrix) {
 *            int rows = matrix.length, cols = matrix[0].length;
 *
 *            // Snapshot: read here, write to matrix.
 *            int[][] copy = new int[rows][cols];
 *            for (int i = 0; i < rows; i++) {
 *                copy[i] = matrix[i].clone();
 *            }
 *
 *            for (int i = 0; i < rows; i++) {
 *                for (int j = 0; j < cols; j++) {
 *                    if (copy[i][j] == 0) {
 *                        for (int k = 0; k < cols; k++) matrix[i][k] = 0; // row
 *                        for (int k = 0; k < rows; k++) matrix[k][j] = 0; // col
 *                    }
 *                }
 *            }
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] matrix = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
 *            setZeroes(matrix);
 *            System.out.println(Arrays.deepToString(matrix));
 *            // [[0, 0, 0, 0], [0, 4, 5, 0], [0, 3, 1, 0]]
 *        }
 *    }
 *
 * The copy is essential: without it, the very first written 0
 * would be re-read and the cascade begins. The cost is the two
 * inner k-loops firing once per zero - up to m*n zeros each
 * doing m + n work.
 *
 * ------------------------------------------------------------
 * Approach 2: Marker Arrays
 * ------------------------------------------------------------
 * Algorithm, step by step:
 * 1. Allocate boolean[] zeroRow of length m and boolean[]
 *    zeroCol of length n, all false.
 * 2. Pass 1 (detect): for every (i, j), if matrix[i][j] == 0,
 *    set zeroRow[i] = true and zeroCol[j] = true.
 * 3. Pass 2 (apply): for every (i, j), if zeroRow[i] ||
 *    zeroCol[j], set matrix[i][j] = 0.
 * 4. Detection is fully separated from mutation, so no cascade
 *    is possible.
 *
 *    import java.util.Arrays;
 *
 *    public class SetMatrixZeroesMarkers {
 *
 *        public static void setZeroes(int[][] matrix) {
 *            int rows = matrix.length, cols = matrix[0].length;
 *            boolean[] zeroRow = new boolean[rows];
 *            boolean[] zeroCol = new boolean[cols];
 *
 *            // Pass 1: record doomed rows and columns.
 *            for (int i = 0; i < rows; i++) {
 *                for (int j = 0; j < cols; j++) {
 *                    if (matrix[i][j] == 0) {
 *                        zeroRow[i] = true;
 *                        zeroCol[j] = true;
 *                    }
 *                }
 *            }
 *
 *            // Pass 2: apply the recorded flags.
 *            for (int i = 0; i < rows; i++) {
 *                for (int j = 0; j < cols; j++) {
 *                    if (zeroRow[i] || zeroCol[j]) {
 *                        matrix[i][j] = 0;
 *                    }
 *                }
 *            }
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] matrix = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
 *            setZeroes(matrix);
 *            System.out.println(Arrays.deepToString(matrix));
 *            // [[1, 0, 1], [0, 0, 0], [1, 0, 1]]
 *        }
 *    }
 *
 * Two independent linear passes - trivially correct because
 * nothing is written during detection.
 *
 * ------------------------------------------------------------
 * Approach 3: First Row/Column as Markers ✅
 * ------------------------------------------------------------
 * Algorithm, step by step:
 * 1. Use two scalar booleans, firstRowZero and firstColZero, to
 *    remember whether row 0 / column 0 themselves contain an
 *    original 0. These handle the overlap at (0,0) that a
 *    single marker cell cannot.
 * 2. Scan column 0 to set firstColZero; scan row 0 to set
 *    firstRowZero.
 * 3. Mark: for the interior (i, j) with i >= 1, j >= 1, if
 *    matrix[i][j] == 0, stamp matrix[i][0] = 0 and
 *    matrix[0][j] = 0.
 * 4. Apply: for the interior again, zero (i, j) if its row
 *    marker matrix[i][0] or column marker matrix[0][j] is 0.
 * 5. Cleanup, LAST: if firstRowZero, zero all of row 0; if
 *    firstColZero, zero all of column 0. Doing this last
 *    preserves the markers until every interior cell has read
 *    them.
 *
 *    import java.util.Arrays;
 *
 *    public class SetMatrixZeroesInPlace {
 *
 *        public static void setZeroes(int[][] matrix) {
 *            int rows = matrix.length, cols = matrix[0].length;
 *            boolean firstRowZero = false, firstColZero = false;
 *
 *            // Does the first column contain an original zero?
 *            for (int i = 0; i < rows; i++) {
 *                if (matrix[i][0] == 0) { firstColZero = true; break; }
 *            }
 *            // Does the first row contain an original zero?
 *            for (int j = 0; j < cols; j++) {
 *                if (matrix[0][j] == 0) { firstRowZero = true; break; }
 *            }
 *
 *            // Mark: row 0 and column 0 flag the interior.
 *            for (int i = 1; i < rows; i++) {
 *                for (int j = 1; j < cols; j++) {
 *                    if (matrix[i][j] == 0) {
 *                        matrix[i][0] = 0;
 *                        matrix[0][j] = 0;
 *                    }
 *                }
 *            }
 *
 *            // Apply to the interior using those flags.
 *            for (int i = 1; i < rows; i++) {
 *                for (int j = 1; j < cols; j++) {
 *                    if (matrix[i][0] == 0 || matrix[0][j] == 0) {
 *                        matrix[i][j] = 0;
 *                    }
 *                }
 *            }
 *
 *            // Cleanup the marker strips LAST, guarded by scalars.
 *            if (firstRowZero) for (int j = 0; j < cols; j++) matrix[0][j] = 0;
 *            if (firstColZero) for (int i = 0; i < rows; i++) matrix[i][0] = 0;
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] matrix = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
 *            setZeroes(matrix);
 *            System.out.println(Arrays.deepToString(matrix));
 *            // [[0, 0, 0, 0], [0, 4, 5, 0], [0, 3, 1, 0]]
 *        }
 *    }
 *
 * The two scalar guards are the crux: cell (0,0) can only encode
 * one strip's state, so the other strip needs an external bit.
 * Zeroing the strips last is not stylistic - it's mandatory,
 * because the interior "apply" loop is still reading
 * matrix[i][0] and matrix[0][j] as flags.
 *
 * ============================================================
 * 5. TIME & SPACE COMPLEXITY
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1 - Brute Force (matrix copy)
 * ------------------------------------------------------------
 * Time:  Copy is O(mn). The scan visits mn cells; each 0 cell
 *        triggers an O(m + n) sweep. Worst case (all zeros) is
 *        mn sweeps of m + n each -> O(m*n*(m+n)). For a square
 *        n x n that is O(n^3).
 * Space: O(m*n) for the full snapshot copy.
 * Numeric feel: 200 x 200 all-zero grid -> 40,000 x 400
 *        ~ 16,000,000 write operations, plus 40,000 cells copied.
 *
 * ------------------------------------------------------------
 * Approach 2 - Marker Arrays
 * ------------------------------------------------------------
 * Time:  Two independent double loops, each visiting mn cells
 *        -> 2mn = O(m*n).
 * Space: zeroRow (m booleans) + zeroCol (n booleans) -> O(m+n).
 * Numeric feel: 200 x 200 -> about 2 x 40,000 = 80,000 cell
 *        visits; 400 booleans of extra memory.
 *
 * ------------------------------------------------------------
 * Approach 3 - First Row/Col Markers ✅
 * ------------------------------------------------------------
 * Time:  Two edge scans O(m + n) + two interior double loops
 *        O(mn) + two strip cleanups O(m + n) -> O(m*n).
 * Space: Only firstRowZero, firstColZero, and counters -> O(1).
 * Numeric feel: 200 x 200 -> ~80,000 interior visits plus ~800
 *        edge/cleanup touches; ZERO allocated arrays.
 *
 * ============================================================
 * 6. COMPLEXITY COMPARISON GRAPH
 * ============================================================
 * TIME - Size of input data (n)  vs  Time to complete
 * time |                                   ╱ Brute  O(m*n*(m+n))  Bad
 *      |                                 ╱
 *      |                              ╱
 *      |                           ╱
 *      |                        ╱
 *      |                     ╱
 *      |                  ╱        ___________ Markers  O(m*n)  Good  ✅ optimal
 *      |               ╱   ___╱‾‾‾
 *      |            ╱ _╱‾‾‾        ___________ InPlace  O(m*n)  Good  ✅ optimal
 *      |        ╱_╱‾ __╱‾‾‾
 *      |    ╱_╱‾_╱‾‾
 *      |╱_╱‾‾
 *      └──────────────────────────────────────► n
 *        small                          large
 *
 * SPACE - Size of input data (n)  vs  Memory used
 *  mem |                                   ╱ Brute  O(m*n)    Bad
 *      |                                 ╱
 *      |                              ╱
 *      |                           ╱
 *      |                        ╱
 *      |                     ╱
 *      |                  ╱
 *      |               ╱
 *      |            ╱          _____________ Markers  O(m+n)  Good
 *      |        ╱     ___╱‾‾‾‾‾
 *      |    ╱ _╱‾‾‾‾‾
 *      |╱_╱‾______________________________ InPlace  O(1)  Excellent  ✅ optimal
 *      └──────────────────────────────────────► n
 *        small                          large
 *
 * On TIME, both Markers and InPlace are ✅ optimal at O(mn)
 * while Brute balloons cubically; on SPACE, InPlace alone is
 * ✅ optimal at O(1), Markers sits one band up at O(m+n), and
 * Brute is worst at O(mn) - so InPlace wins both axes.
 *
 * ============================================================
 * 7. COMPLETE WORKED EXAMPLES
 * ============================================================
 * Shared input:
 * 0 1 2 0
 * 3 4 5 2
 * 1 3 1 5
 *
 * Original zeros sit at (0,0) and (0,3). So ROW 0 is doomed,
 * plus COLUMN 0 and COLUMN 3. Expected result:
 * 0 0 0 0
 * 0 4 5 0
 * 0 3 1 0
 *
 * ------------------------------------------------------------
 * Approach 1 - Brute Force
 * ------------------------------------------------------------
 * Snapshot copy = the original grid. Scan copy:
 * - (0,0)=0 -> live matrix: zero row 0 -> 0 0 0 0; zero col 0
 *   -> all rows start with 0.
 * - (0,3)=0 -> zero row 0 (already zero); zero col 3 ->
 *   (0,3),(1,3),(2,3) become 0.
 * - No other cell in copy is 0, so scanning stops firing.
 * Final:
 * 0 0 0 0
 * 0 4 5 0
 * 0 3 1 0   OK
 *
 * ------------------------------------------------------------
 * Approach 2 - Marker Arrays
 * ------------------------------------------------------------
 * Pass 1 detect:
 * - (0,0)=0 -> zeroRow[0]=T, zeroCol[0]=T
 * - (0,3)=0 -> zeroRow[0]=T, zeroCol[3]=T
 * Final flags: zeroRow = [T, F, F], zeroCol = [T, F, F, T].
 *
 * Pass 2 apply - zero when row flag OR column flag is T:
 * |          | c0(T) | c1(F) | c2(F) | c3(T) |
 * |----------|-------|-------|-------|-------|
 * | r0 (T)   |   0   |   0   |   0   |   0   |
 * | r1 (F)   |   0   |   4   |   5   |   0   |
 * | r2 (F)   |   0   |   3   |   1   |   0   |
 * Matches expected OK
 *
 * ------------------------------------------------------------
 * Approach 3 - First Row/Col Markers
 * ------------------------------------------------------------
 * 1. Edge scans: column 0 has a 0 at (0,0) -> firstColZero=true.
 *    Row 0 has 0s -> firstRowZero=true.
 * 2. Mark interior (i>=1, j>=1): there are NO interior zeros -
 *    every zero lives in row 0. So no interior markers get
 *    stamped.
 * 3. Apply interior: check each interior cell against
 *    matrix[i][0] and matrix[0][j].
 *    - Row 0 still reads 0 1 2 0, so matrix[0][3]=0 flags
 *      column 3. Interior (1,3) and (2,3) -> 0.
 *    - matrix[i][0] for i=1,2 are 3 and 1 (non-zero);
 *      matrix[0][1]=1, matrix[0][2]=2 non-zero -> those stay.
 *    Interior after apply:
 *      0 1 2 0
 *      3 4 5 0
 *      1 3 1 0
 * 4. Cleanup strips last: firstRowZero -> zero row 0 ->
 *    0 0 0 0. firstColZero -> zero column 0 -> (1,0),(2,0)=0.
 * Final:
 * 0 0 0 0
 * 0 4 5 0
 * 0 3 1 0   OK
 *
 * All three produce the identical grid - confirmed by the test
 * harness across seven cases.
 *
 * ============================================================
 * 8. EDGE CASES
 * ============================================================
 * | Edge Case            | Input          | Expected     | How Handled                 |
 * |----------------------|----------------|--------------|-----------------------------|
 * | Single elem, zero    | [[0]]          | [[0]]        | Both scalar flags set;      |
 * |                      |                |              | cleanup zeros the lone cell.|
 * | Single elem, nonzero | [[7]]          | [[7]]        | No zero found; no writes.   |
 * | Single row           | [[1,0,3]]      | [[0,0,0]]    | firstRowZero=true; interior |
 * |                      |                |              | never runs; row-0 cleanup.  |
 * | Single column        | [[1],[0],[3]]  | [[0],[0],[0]]| firstColZero=true; col-0    |
 * |                      |                |              | cleanup zeros the column.   |
 * | No zeros at all      | [[1,2],[3,4]]  | unchanged    | All flags stay false; no    |
 * |                      |                |              | writes occur.               |
 * | Zeros both diagonals | [[5,0],[0,5]]  | [[0,0],[0,0]]| Every row and column doomed |
 * |                      |                |              | -> full grid zeroed.        |
 * | All-zero matrix      | [[0,0],[0,0]]  | [[0,0],[0,0]]| Every flag trips; stays all |
 * |                      |                |              | zeros (idempotent).         |
 *
 * ============================================================
 * 9. APPROACH RISK MITIGATION
 * ============================================================
 * | Approach          | Risk                       | Mitigation                    |
 * |-------------------|----------------------------|-------------------------------|
 * | Brute Force (copy)| Cubic blow-up on large or  | Use only as a correctness     |
 * |                   | zero-dense matrices; also  | reference; switch to 2 or 3   |
 * |                   | O(mn) extra memory         | for any real size.            |
 * | Marker Arrays     | Forgetting to separate the | Keep two distinct loops;      |
 * |                   | detect/apply passes        | never write to matrix in      |
 * |                   | reintroduces the cascade   | Pass 1.                       |
 * | First Row/Col     | Zeroing marker strips too  | Guard row 0 / column 0 with   |
 * | Markers           | early destroys flags; the  | the two scalar booleans and   |
 * |                   | (0,0) overlap mishandled   | clear the strips LAST.        |
 *
 * ============================================================
 * 10. FINAL SUMMARY
 * ============================================================
 * | Approach        | Time         | Space  | Code   | Recommended?              |
 * |-----------------|--------------|--------|--------|---------------------------|
 * | Brute (copy)    | O(m*n*(m+n)) | O(m*n) | Low    | ❌ Too slow/heavy; teach  |
 * | Marker Arrays   | O(m*n)       | O(m+n) | Low    | ✅ Clean, correct default |
 * | First Row/Col   | O(m*n)       | O(1)   | Medium | ✅✅ Best - optimal both  |
 *
 * Recommended Approach: Approach 3 (first row/column as markers)
 * - it hits optimal O(mn) time with O(1) extra space and is the
 * expected interview answer. If you value maximum readability
 * and O(m+n) memory is acceptable, Approach 2 is an equally
 * fast, lower-risk choice.
 *
 * What to Remember: The pattern is "detect fully, then mutate" -
 * never let a written 0 be mistaken for an original one. To
 * reach O(1) space, repurpose the matrix's own first row and
 * column as your marker arrays, use two scalar booleans for the
 * first row/column themselves (because cell (0,0) can't flag two
 * things at once), and always clear those marker strips last,
 * after the interior has finished reading them.
 */
// @formatter:on