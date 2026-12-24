class Solution {
    private static final long MOD = 1_000_000_007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        if (n < k) {
            return (int) (arr[n] % MOD);
        }

        long[] f = new long[n + 1];
        long prod = 1L;
        int zeroCount = 0;

        for (int i = 0; i < k; i++) {
            long val = arr[i] % MOD;
            f[i] = val;
            if (val == 0L) {
                zeroCount++;
            } else {
                prod = (prod * val) % MOD;
            }
        }

        for (int i = k; i <= n; i++) {
            f[i] = (zeroCount > 0) ? 0L : prod;

            // Add f[i] to window
            long inVal = f[i];
            if (inVal == 0L) {
                zeroCount++;
            } else {
                prod = (prod * inVal) % MOD;
            }

            // Remove f[i - k] from window
            long outVal = f[i - k];
            if (outVal == 0L) {
                zeroCount--;
            } else {
                prod = (prod * modInverse(outVal, MOD)) % MOD;
            }
        }

        return (int) f[n];
    }

    private long modInverse(long a, long mod) {
        return modPow(a, mod - 2, mod);
    }

    private long modPow(long base, long exp, long mod) {
        long res = 1L;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                res = (res * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1L;
        }
        return res;
    }
}