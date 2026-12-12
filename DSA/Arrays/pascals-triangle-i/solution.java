class Solution {
    public int pascalTriangleI(int r, int c) {
            int row = r - 1; // Convert row to zero-based indexing
    int col = c - 1; // Convert column to zero-based indexing

    // Use the smaller side of the combination to reduce iterations.
    col = Math.min(col, row - col);

    long value = 1;

    for (int i = 1; i <= col; i++) {
        value = value * (row - i + 1) / i;
    }

    return (int) value;

    }
}