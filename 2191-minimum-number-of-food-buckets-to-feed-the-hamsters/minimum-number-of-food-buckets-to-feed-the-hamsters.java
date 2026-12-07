class Solution {
    public int minimumBuckets(String hamsters) {
        if (!hamsters.contains(".") || hamsters.contains("HHH") || hamsters.startsWith("HH") || hamsters.endsWith("HH")) return -1;
        
        int lastFoodIdx = -1;
        int n = hamsters.length();
        int total = 0;
        // int emptyCount = 0;
        for (int i = 0; i < n; i++) {
            char ch = hamsters.charAt(i);
            if (ch == '.') {
                // emptyCount++;
                continue;
            }
            if (ch == 'H') {
                
                // if (i > 0 && (i == 1 || i == n - 1) && ch == 'H' && hamsters.charAt(i - 1) == 'H') return -1;
                
                // if (i > 0 && i < n - 1 && hamsters.charAt(i - 1) == 'H' && hamsters.charAt(i - 1) == 'H') return -1;

                if (i > 0 && lastFoodIdx != -1 && lastFoodIdx == i - 1) continue;
                if (i < n -1 && hamsters.charAt(i + 1) == '.') {
                    lastFoodIdx = i + 1;
                    total += 1;
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    lastFoodIdx = i - 1;
                    total += 1;
                }
            }
        }
        return total;
    }
}