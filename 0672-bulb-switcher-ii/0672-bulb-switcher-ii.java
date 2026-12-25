class Solution {
    public int flipLights(int n, int presses) {
        Set<String> set = new HashSet<>();

        int limit = Math.min(n, 6);

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            StringBuilder sb = new StringBuilder();

            for (int i = 1; i <= limit; i++) {
                int flips = 0;

                if ((mask & 1) != 0) flips++;
                if ((mask & 2) != 0 && i % 2 == 0) flips++;
                if ((mask & 4) != 0 && i % 2 == 1) flips++;
                if ((mask & 8) != 0 && i % 3 == 1) flips++;

                sb.append(flips % 2 == 0 ? '1' : '0');
            }

            set.add(sb.toString());
        }

        return set.size();
    }
}
