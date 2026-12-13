class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> seen = new HashSet<>();

        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            int result = 0;
            while (n > 0) {
                int ld = n % 10;
                result += (ld * ld);
                n = n / 10;
            }
            n = result;
        }

        return n == 1;
    }
}