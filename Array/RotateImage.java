package Array;

import java.util.Arrays;

public class RotateImage {
    public static void main(String[] args) {
        RotateImage rotateImage = new RotateImage();

        rotateImage.rotateAuxiliaryMatrix(new int[][] {
                { 5, 1, 9, 11 },
                { 2, 4, 8, 10 },
                { 13, 3, 6, 7 },
                { 15, 14, 12, 16 }
        });
        rotateImage.rotateAuxiliaryMatrix(new int[][] { { 5, 1, 9, 11 }, { 2, 4, 8, 10 }, { 13, 3, 6, 7 },
                { 15, 14, 12, 16 }
        });
        System.out.println("----------------------------------");
        rotateImage.rotateTransposeReverse(new int[][] {
                { 5, 1, 9, 11 },
                { 2, 4, 8, 10 },
                { 13, 3, 6, 7 },
                { 15, 14, 12, 16 }
        });
        rotateImage.rotateTransposeReverse(new int[][] { { 5, 1, 9, 11 }, { 2, 4, 8, 10 }, { 13, 3, 6, 7 },
                { 15, 14, 12, 16 }
        });
        System.out.println("----------------------------------");
        rotateImage.rotateFourWayCyclicSwap(new int[][] {
                { 5, 1, 9, 11 },
                { 2, 4, 8, 10 },
                { 13, 3, 6, 7 },
                { 15, 14, 12, 16 }
        });
        rotateImage.rotateFourWayCyclicSwap(new int[][] { { 5, 1, 9, 11 }, { 2, 4, 8, 10 }, { 13, 3, 6, 7 },
                { 15, 14, 12, 16 }
        });

    }

    // @formatter:off
    /*
     * 
     * https://leetcode.com/problems/rotate-image/description/
     * 
     * You are given an n x n 2D matrix representing an image, rotate the image by
     * 90 degrees (clockwise).
     * 
     * You have to rotate the image in-place, which means you have to modify the
     * input 2D matrix directly. DO NOT allocate another 2D matrix and do the
     * rotation.
     * 
     * 
     * 
     * Example 1:
     * 
     * 
     * Input:
     * int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
     * 
     * Output: [[7,4,1],[8,5,2],[9,6,3]]
     * Example 2:
     * 
     * 
     * Input:
     * int[][] matrix = new int[][]{{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7},
     * {15, 14, 12, 16}};
     * 
     * Output: [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]
     * 
     * 
     * Constraints:
     * 
     * n == matrix.length == matrix[i].length
     * 1 <= n <= 20
     * -1000 <= matrix[i][j] <= 1000
     */
    // @formatter:on

    // @formatter:off
    /**
     * 
     * | Approach            | Time   | Space  | Code Complexity | Recommended?                              |
     * |---------------------|--------|--------|-----------------|-------------------------------------------|
     * | Auxiliary matrix    | O(n^2) | O(n^2) | Very low        | ❌ not for production - fails in-place    |
     * 
     * @param matrix
     */
    // @formatter:on
    public void rotateAuxiliaryMatrix(int[][] matrix) {
        int n = matrix.length;
        int[][] rotated = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                rotated[i][j] = matrix[n - 1 - j][i];
            }
        }

        for (int i = 0; i < n; i++) {
            System.arraycopy(rotated[i], 0, matrix[i], 0, n);
        }
        System.out.println("" + Arrays.deepToString(matrix));
    }

    // @formatter:off
    /**
     * 
     * | Approach            | Time   | Space  | Code Complexity | Recommended?                              |
     * |---------------------|--------|--------|-----------------|-------------------------------------------|
     * | Transpose + reverse | O(n^2) | O(1)   | Low             | ✅✅ best - shortest, safest in-place     |
     * 
     * @param matrix
     */
    // @formatter:on
    public void rotateTransposeReverse(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            for (int a = 0, b = n - 1; a < b; a++, b--) {
                int temp = matrix[i][a];
                matrix[i][a] = matrix[i][b];
                matrix[i][b] = temp;
            }
        }
        System.out.println("" + Arrays.deepToString(matrix));
    }

    // @formatter:off
    /**
     * 
     * | Approach            | Time   | Space  | Code Complexity | Recommended?                              |
     * |---------------------|--------|--------|-----------------|-------------------------------------------|
     * | Four-way cyclic swap| O(n^2) | O(1)   | Medium          | ✅ acceptable - optimal but index-heavy   |
     * 
     * @param matrix
     */
    // @formatter:on
    public void rotateFourWayCyclicSwap(int[][] matrix) {
        int matrixLength = matrix.length - 1;
        int level = 0;
        int totalNumberOFLevels = matrix.length / 2;
        while (level < totalNumberOFLevels) {
            for (int i = level; i < matrixLength; i++) {
                swap(matrix, level, i, i, matrixLength);
                swap(matrix, level, i, matrixLength, matrixLength - i + level);
                swap(matrix, level, i, matrixLength - i + level, level);
            }
            level++;
            matrixLength--;
        }
        System.out.println("" + Arrays.deepToString(matrix));
    }

    public void swap(int[][] matrix, int first, int second, int third, int fourth) {
        int temp = matrix[first][second];
        matrix[first][second] = matrix[third][fourth];
        matrix[third][fourth] = temp;
    }
}

// @formatter:off
/*
 * ============================================================
 * ROTATE IMAGE - DEEP DIVE EXPLANATION
 * ============================================================
 * LeetCode #48  |  Difficulty: Medium
 *
 * ============================================================
 * 1. PROBLEM STATEMENT
 * ============================================================
 * ------------------------------------------------------------
 * What is the Problem?
 * ------------------------------------------------------------
 * You are given an n x n 2D matrix representing an image. You must
 * rotate the image 90 degrees CLOCKWISE. The rotation must be done
 * IN-PLACE: modify the input matrix directly; you may NOT allocate a
 * second n x n matrix and copy into it.
 *
 * ------------------------------------------------------------
 * Input Format
 * ------------------------------------------------------------
 * int[][] matrix - a square grid with
 *   matrix.length == matrix[0].length == n.
 *
 * ------------------------------------------------------------
 * Output Format
 * ------------------------------------------------------------
 * Nothing is returned (void). The rotation is applied by mutating
 * matrix itself.
 *
 * ------------------------------------------------------------
 * Constraints
 * ------------------------------------------------------------
 *   n == matrix.length == matrix[i].length
 *   1 <= n <= 20
 *   -1000 <= matrix[i][j] <= 1000
 *
 * ------------------------------------------------------------
 * What Exactly Needs to Be Computed?
 * ------------------------------------------------------------
 * For a clockwise 90 rotation, the element originally at row i,
 * column j must end up at row j, column n-1-i. Reading the mapping
 * the other way, the cell that LANDS at (i, j) came from (n-1-j, i).
 * Net effect: the first row becomes the last column, the second row
 * becomes the second-to-last column, and so on.
 *
 * ------------------------------------------------------------
 * Quick Example
 * ------------------------------------------------------------
 *   Input          Output (clockwise 90)
 *   1 2 3            7 4 1
 *   4 5 6     ->     8 5 2
 *   7 8 9            9 6 3
 *
 * Row [1,2,3] became the rightmost column (top-to-bottom);
 * row [7,8,9] became the leftmost column.
 *
 * ============================================================
 * 2. INTUITION
 * ============================================================
 * ------------------------------------------------------------
 * Core Idea in Simple Terms
 * ------------------------------------------------------------
 * A clockwise rotation factors into two ordinary operations you
 * already know: flip the matrix over its main diagonal (TRANSPOSE),
 * then mirror each row left-to-right (REVERSE). Do those two in
 * sequence and the matrix has rotated 90 clockwise - no coordinate
 * arithmetic to track mid-flight.
 *
 * ------------------------------------------------------------
 * How a Human Reasons About It
 * ------------------------------------------------------------
 * Picture the grid as a physical sheet of paper.
 *   1. Where does the top row go? In a clockwise turn it swings to
 *      the right edge and becomes the right column.
 *   2. That "row becomes column" swap is exactly what TRANSPOSING
 *      does - reflecting across the top-left -> bottom-right diagonal
 *      turns matrix[i][j] into matrix[j][i].
 *   3. Transpose alone reflects, it does not rotate - afterward the
 *      top row is a correct column but in reversed order.
 *   4. Fixing the order is just REVERSING each row. That slides each
 *      element to its final rotated position.
 *   5. Alternatively, move elements in GROUPS OF FOUR: any cell and
 *      the three it displaces form a cycle, rotated with one temp,
 *      one concentric ring at a time.
 *
 * ------------------------------------------------------------
 * What Makes This Tricky?
 * ------------------------------------------------------------
 * | Challenge               | Why it's tricky                       |
 * |-------------------------|---------------------------------------|
 * | In-place requirement    | Can't build the answer in a fresh     |
 * |                         | matrix; must overwrite live cells.    |
 * | Overwriting live data   | Moving one element clobbers another,  |
 * |                         | so save displaced values (temp/4-cyc).|
 * | Getting direction right | Clockwise vs counter flips which      |
 * |                         | reversal you do; off-by-one gives the |
 * |                         | mirror answer silently.               |
 * | Ring index bookkeeping  | first, last and offset used at once;  |
 * |                         | one wrong index corrupts the ring.    |
 * | Not re-swapping         | Transpose must touch only j > i, ring |
 * |                         | loop must stop at last-1, or you swap |
 * |                         | pairs twice and undo the work.        |
 *
 * ============================================================
 * 3. APPROACH OVERVIEW
 * ============================================================
 * | # | Approach            | Key Idea                    | Best Used When        | Time   | Space      |
 * |---|---------------------|-----------------------------|-----------------------|--------|------------|
 * | 1 | Auxiliary matrix    | Copy matrix[i][j] into      | Clarity over memory;  | O(n^2) | O(n^2)     |
 * |   |                     | result[j][n-1-i], copy back | warm-up reasoning     |        |            |
 * | 2 | Transpose + reverse | Reflect across main         | Cleanest in-place     | O(n^2) | O(1) ✅    |
 * |   | rows                | diagonal, reverse each row  | code ✅               |        |            |
 * | 3 | Four-way cyclic     | Rotate 4 cells at a time    | Move each element     | O(n^2) | O(1) ✅    |
 * |   | swap (layers)       | around rings, one temp      | once, no second pass  |        |            |
 *
 * Every approach must touch all n^2 cells, so NO approach beats
 * O(n^2) time - that is the hard floor. The separating axis is
 * SPACE. Approach 1 is easiest to reason about but allocates another
 * O(n^2) grid, violating the in-place spirit. Approaches 2 and 3
 * both reach optimal O(1) extra space; they tie on both axes and
 * differ only in paradigm. Transpose + reverse (Approach 2) is the
 * recommended optimal - shortest, hardest to get wrong. The four-way
 * swap (Approach 3) is equally optimal but more index-heavy. Both
 * are ✅ on space; prefer Approach 2 for readability.
 *
 * ============================================================
 * 4. DETAILED SOLUTIONS IN JAVA
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1: Auxiliary Matrix
 * ------------------------------------------------------------
 * Algorithm:
 *   1. Read n = matrix.length.
 *   2. Allocate a fresh n x n array 'rotated'.
 *   3. For every cell (i, j), write rotated[i][j] = matrix[n-1-j][i].
 *   4. Copy 'rotated' back into 'matrix' row by row.
 *
 *    public class RotateImageAux {
 *        public static void rotate(int[][] matrix) {
 *            int n = matrix.length;
 *            int[][] rotated = new int[n][n];
 *            for (int i = 0; i < n; i++) {
 *                for (int j = 0; j < n; j++) {
 *                    // cell landing at (i, j) came from (n-1-j, i)
 *                    rotated[i][j] = matrix[n - 1 - j][i];
 *                }
 *            }
 *            for (int i = 0; i < n; i++) {
 *                System.arraycopy(rotated[i], 0, matrix[i], 0, n);
 *            }
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
 *            rotate(matrix);
 *            for (int[] row : matrix)
 *                System.out.println(java.util.Arrays.toString(row));
 *            // Expected: [7,4,1] [8,5,2] [9,6,3]
 *        }
 *    }
 *
 * The formula rotated[i][j] = matrix[n-1-j][i] is the inverse of the
 * forward map (i,j) -> (j, n-1-i), solved for the source of a given
 * destination.
 *
 * ------------------------------------------------------------
 * Approach 2: Transpose + Reverse Rows
 * ------------------------------------------------------------
 * Algorithm:
 *   1. Transpose: for each i, for each j > i, swap matrix[i][j] with
 *      matrix[j][i]. The j > i guard visits each off-diagonal pair
 *      once; without it you swap twice and undo the transpose.
 *   2. Reverse each row: two pointers a (start), b (end), swap and
 *      walk inward until they meet.
 *   3. The matrix now holds the clockwise-rotated image, in place.
 *
 *    public class RotateImageTranspose {
 *        public static void rotate(int[][] matrix) {
 *            int n = matrix.length;
 *            // Step 1: transpose across the main diagonal
 *            for (int i = 0; i < n; i++) {
 *                for (int j = i + 1; j < n; j++) {
 *                    int temp = matrix[i][j];
 *                    matrix[i][j] = matrix[j][i];
 *                    matrix[j][i] = temp;
 *                }
 *            }
 *            // Step 2: reverse each row
 *            for (int i = 0; i < n; i++) {
 *                for (int a = 0, b = n - 1; a < b; a++, b--) {
 *                    int temp = matrix[i][a];
 *                    matrix[i][a] = matrix[i][b];
 *                    matrix[i][b] = temp;
 *                }
 *            }
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] matrix = {{5, 1, 9, 11}, {2, 4, 8, 10},
 *                              {13, 3, 6, 7}, {15, 14, 12, 16}};
 *            rotate(matrix);
 *            for (int[] row : matrix)
 *                System.out.println(java.util.Arrays.toString(row));
 *            // Expected: [15,13,2,5] [14,3,4,1] [12,6,8,9] [16,7,10,11]
 *        }
 *    }
 *
 * Why it works: transpose sends (i,j) -> (j,i); reversing row j then
 * sends column i to column n-1-i, so the net map is (i,j) ->
 * (j, n-1-i) - exactly clockwise. Counter-clockwise would reverse
 * each row FIRST, or transpose then reverse COLUMNS.
 *
 * ------------------------------------------------------------
 * Approach 3: Four-Way Cyclic Swap (Layer by Layer)
 * ------------------------------------------------------------
 * Algorithm:
 *   1. Process the matrix as concentric rings, layer = 0 (outermost)
 *      up to n/2 - 1. Center of odd n never moves, so n/2 layers do.
 *   2. For each layer, first = layer, last = n-1-layer.
 *   3. Walk i from first to last-1. Compute off = i - first and
 *      rotate the four cells in one cycle with a single temp,
 *      top -> right -> bottom -> left -> top.
 *   4. Each element is written exactly once; no second pass.
 *
 *    public class RotateImageCyclic {
 *        public static void rotate(int[][] matrix) {
 *            int n = matrix.length;
 *            for (int layer = 0; layer < n / 2; layer++) {
 *                int first = layer;
 *                int last = n - 1 - layer;
 *                for (int i = first; i < last; i++) {
 *                    int off = i - first;
 *                    int top = matrix[first][i];                  // save top
 *                    matrix[first][i] = matrix[last - off][first];         // left  -> top
 *                    matrix[last - off][first] = matrix[last][last - off]; // bottom-> left
 *                    matrix[last][last - off] = matrix[i][last];           // right -> bottom
 *                    matrix[i][last] = top;                                // top   -> right
 *                }
 *            }
 *        }
 *
 *        public static void main(String[] args) {
 *            int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
 *            rotate(matrix);
 *            for (int[] row : matrix)
 *                System.out.println(java.util.Arrays.toString(row));
 *            // Expected: [7,4,1] [8,5,2] [9,6,3]
 *        }
 *    }
 *
 * off = i - first keeps the four corner-relative positions in sync as
 * i advances: the top moves right along its row, so its mirror on the
 * left edge must move UP by the same amount, hence last - off.
 *
 * ============================================================
 * 5. TIME & SPACE COMPLEXITY
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1 - Auxiliary Matrix
 * ------------------------------------------------------------
 *   Time O(n^2): fill loop runs n x n with O(1) work; copy-back is
 *     another n^2. Total 2n^2 -> O(n^2).
 *   Space O(n^2): the 'rotated' grid holds n^2 ints.
 *   n = 20: ~400 fill writes + ~400 copy-back = ~800 ops, 400 ints
 *     extra memory.
 *
 * ------------------------------------------------------------
 * Approach 2 - Transpose + Reverse Rows
 * ------------------------------------------------------------
 *   Time O(n^2): transpose ~n^2/2 swaps (only j > i); reversal
 *     ~n^2/2 swaps. Sum ~n^2 -> O(n^2).
 *   Space O(1): only a scalar temp.
 *   n = 20: ~190 transpose swaps + 200 reversal swaps = ~390 swaps,
 *     0 extra arrays.
 *
 * ------------------------------------------------------------
 * Approach 3 - Four-Way Cyclic Swap
 * ------------------------------------------------------------
 *   Time O(n^2): total 4-cycles = n^2/4, each doing 4 moves -> n^2
 *     element moves -> O(n^2).
 *   Space O(1): single 'top' temp plus index variables.
 *   n = 20: ~100 four-cell cycles x 4 = 400 moves, 0 extra arrays.
 *
 * All three are O(n^2) time - unavoidable, since correctness requires
 * touching every cell. The separation is purely in memory.
 *
 * ============================================================
 * 6. COMPLEXITY COMPARISON GRAPH
 * ============================================================
 * All three share O(n^2) time, so the time curves overlap (one shape).
 * On memory, the aux approach climbs as O(n^2) while the two in-place
 * methods stay flat at O(1).
 *
 * TIME - Size of input data (n)  vs  Time to complete
 * time |                                  ╱ All three  O(n^2)  Bad  ✅ optimal
 *      |                            ╱                  (floor: every cell moves)
 *      |                      ╱
 *      |                ╱
 *      |           ╱_ _╱‾
 *      |      ╱_╱‾‾
 *      |  ╱_╱‾
 *      |╱_╱‾
 *      └──────────────────────────────────────► n
 *        small                          large
 *
 * SPACE - Size of input data (n)  vs  Memory used
 *  mem |                                  ╱ Aux matrix  O(n^2)  Bad
 *      |                            ╱
 *      |                      ╱
 *      |                ╱
 *      |           ╱_ _╱‾
 *      |      ╱_╱‾‾
 *      |  ╱_╱‾
 *      |╱________________________________ Transpose+Reverse / Cyclic  O(1)  Excellent  ✅ optimal
 *      └──────────────────────────────────────► n
 *        small                          large
 *
 * Reading them: on TIME all three tie at O(n^2) - jointly ✅ optimal.
 * On SPACE, Transpose+Reverse and Cyclic sit flat at O(1) (✅ optimal)
 * while the aux matrix grows quadratically; the aux method is easiest
 * to read but the only one that fails the in-place goal.
 *
 * ============================================================
 * 7. COMPLETE WORKED EXAMPLES
 * ============================================================
 * ------------------------------------------------------------
 * Approach 1 - Auxiliary Matrix on [[1,2,3],[4,5,6],[7,8,9]], n=3
 * formula rotated[i][j] = matrix[n-1-j][i]
 * ------------------------------------------------------------
 * | Dest (i,j) | Source (n-1-j, i) | Value |
 * |------------|-------------------|-------|
 * | (0,0)      | (2,0)             | 7     |
 * | (0,1)      | (1,0)             | 4     |
 * | (0,2)      | (0,0)             | 1     |
 * | (1,0)      | (2,1)             | 8     |
 * | (1,1)      | (1,1)             | 5     |
 * | (1,2)      | (0,1)             | 2     |
 * | (2,0)      | (2,2)             | 9     |
 * | (2,1)      | (1,2)             | 6     |
 * | (2,2)      | (0,2)             | 3     |
 * Result [[7,4,1],[8,5,2],[9,6,3]], copied back into matrix. OK
 *
 * ------------------------------------------------------------
 * Approach 2 - Transpose + Reverse on
 * [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]], n=4
 * ------------------------------------------------------------
 * After transpose (swap [i][j] with [j][i] for j>i):
 *    5  2 13 15
 *    1  4  3 14
 *    9  8  6 12
 *   11 10  7 16
 * After reversing each row:
 *   15 13  2  5
 *   14  3  4  1
 *   12  6  8  9
 *   16  7 10 11
 * Matches the canonical expected output. OK
 *
 * ------------------------------------------------------------
 * Approach 3 - Four-Way Cyclic Swap on [[1,2,3],[4,5,6],[7,8,9]], n=3
 * Only layer=0 runs (n/2=1); first=0, last=2. Inner loop i=0,1:
 * ------------------------------------------------------------
 * | Step | i | off | Cycle (top<-left<-bottom<-right<-top)          | Matrix after            |
 * |------|---|-----|-----------------------------------------------|-------------------------|
 * | 1    | 0 | 0   | save m[0][0]=1; m[0][0]<-m[2][0]=7;            | [[7,2,1],[4,5,6],       |
 * |      |   |     | m[2][0]<-m[2][2]=9; m[2][2]<-m[0][2]=3;        |  [9,8,3]]               |
 * |      |   |     | m[0][2]<-1                                     |                         |
 * | 2    | 1 | 1   | save m[0][1]=2; m[0][1]<-m[1][0]=4;            | [[7,4,1],[8,5,2],       |
 * |      |   |     | m[1][0]<-m[2][1]=8; m[2][1]<-m[1][2]=6;        |  [9,6,3]]               |
 * |      |   |     | m[1][2]<-2                                     |                         |
 * Center m[1][1]=5 never moves. Final [[7,4,1],[8,5,2],[9,6,3]]. OK
 *
 * ============================================================
 * 8. EDGE CASES
 * ============================================================
 * | Edge Case            | Input                | Expected Output | How Handled                              |
 * |----------------------|----------------------|-----------------|------------------------------------------|
 * | Single element (n=1) | [[1]]                | [[1]]           | Transpose j>i never runs; reverse a<b    |
 * |                      |                      |                 | never runs; cyclic layer<0 never runs -  |
 * |                      |                      |                 | untouched, correct.                      |
 * | Smallest even (n=2)  | [[1,2],[3,4]]        | [[3,1],[4,2]]   | Transpose swaps (0,1)<->(1,0); reverse   |
 * |                      |                      |                 | flips each 2-row; cyclic runs one 4-cyc. |
 * | Odd n center cell    | any 3x3, 5x5         | center fixed    | Cyclic stops at last-1 and n/2 layers    |
 * |                      |                      |                 | leave the exact center alone; transpose  |
 * |                      |                      |                 | leaves the diagonal until reversal.      |
 * | Negative / max vals  | [[-1000,1000], ...]  | rotated normally| Values are only moved, never combined -  |
 * |                      |                      |                 | any value in range carries through.      |
 * | All-equal elements   | [[7,7],[7,7]]        | [[7,7],[7,7]]   | Swaps occur but yield an identical grid; |
 * |                      |                      |                 | duplicates do not affect correctness.    |
 *
 * The problem guarantees n >= 1, so empty/null is out of scope; each
 * method degrades gracefully to a no-op at n=1.
 *
 * ============================================================
 * 9. APPROACH RISK MITIGATION
 * ============================================================
 * | Approach            | Risk                              | Mitigation                                  |
 * |---------------------|-----------------------------------|---------------------------------------------|
 * | Auxiliary matrix    | Violates in-place; interviewer    | Present as a warm-up, then convert to       |
 * |                     | may reject it                     | Approach 2; remember to copy result BACK    |
 * |                     |                                   | into matrix, not just build rotated.        |
 * | Transpose + reverse | Transpose from j=0 double-swaps   | Start inner transpose at j = i + 1; reverse |
 * |                     | and undoes itself; wrong axis     | each ROW for clockwise (reverse each COLUMN |
 * |                     | yields counter-clockwise          | for counter-clockwise).                     |
 * | Four-way cyclic     | Off-by-one in first/last/off      | Loop i from first to last-1, derive         |
 * | swap                | corrupts the ring; i to last      | off = i - first, and dry-run one ring on    |
 * |                     | reprocesses a corner              | paper before trusting it.                   |
 *
 * ============================================================
 * 10. FINAL SUMMARY
 * ============================================================
 * | Approach            | Time   | Space  | Code Complexity | Recommended?                              |
 * |---------------------|--------|--------|-----------------|-------------------------------------------|
 * | Auxiliary matrix    | O(n^2) | O(n^2) | Very low        | ❌ not for production - fails in-place    |
 * | Transpose + reverse | O(n^2) | O(1)   | Low             | ✅✅ best - shortest, safest in-place     |
 * | Four-way cyclic swap| O(n^2) | O(1)   | Medium          | ✅ acceptable - optimal but index-heavy   |
 *
 * Recommended Approach: Transpose + reverse each row - hits optimal
 * O(n^2) time / O(1) space and is the least error-prone to write and
 * verify; reach for the four-way cyclic swap only if asked to move
 * each element exactly once in a single pass.
 *
 * What to Remember: A clockwise rotation = TRANSPOSE + REVERSE EACH
 * ROW (counter-clockwise = transpose + reverse each column, or
 * reverse rows then transpose). Time is fixed at O(n^2) for any
 * correct method since every cell must move, so the whole contest is
 * about space - stay in-place with O(1) extra memory. The one bug
 * that bites everyone is double-swapping: guard the transpose with
 * j > i and stop the ring loop at last - 1.
 */
// @formatter:on
