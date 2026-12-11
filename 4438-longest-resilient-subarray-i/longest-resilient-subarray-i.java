class Solution {
    public int resilientSubarray(int[] A, int k) {
        int res = 0, cnt = 0;
        for (int i = 0; i < A.length; i++) {
            if (i > 0 && A[i] % k == A[i - 1] % k) {
                cnt++;
            } else {
                cnt = 1;
            }
            if (1L * A[i] * (cnt - 1) % k == 0) {
                res = Math.max(res, cnt);
            }
        }
        return res;
    }
}