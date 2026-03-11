class Solution {
    public int bitwiseComplement(int n) {
        String s = Integer.toBinaryString(n);

        int res = 0;
        boolean skip = true;
        int k = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1' && skip) {
                k++;
            }
            if (s.charAt(i) == '0') {
                skip = false;
                res |= 1 << (s.length() - 1 - i);

            }
        }

        return res;
    }
}