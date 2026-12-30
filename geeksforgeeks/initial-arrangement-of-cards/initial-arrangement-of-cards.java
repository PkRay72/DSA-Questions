class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];
       
        for (int i = 1; i <= n; i++) {
            bit[i] += 1;
            int parent = i + (i & -i);
            if (parent <= n) {
                bit[parent] += bit[i];
            }
        }

        int[] ans = new int[n];
        int rem = n;
        int pos = 0;
        int maxBit = Integer.highestOneBit(n);

        for (int val = 1; val <= n; val++) {
            pos = (pos + val) % rem;
            int k = pos + 1;

            
            int idx = 0;
            for (int step = maxBit; step != 0; step >>= 1) {
                int next = idx + step;
                if (next <= n && bit[next] < k) {
                    idx = next;
                    k -= bit[idx];
                }
            }
            idx++; 

            ans[idx - 1] = val;

           
            for (int i = idx; i <= n; i += i & -i) {
                bit[i] -= 1;
            }
            rem--;
        }

        ArrayList<Integer> res = new ArrayList<>(n);
        for (int x : ans) {
            res.add(x);
        }
        return res;
    }
}