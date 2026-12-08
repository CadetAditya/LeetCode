
class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == '.' || arr[i] == 'f')
                continue;

            // Already fed by a bucket on the left
            if (i > 0 && arr[i - 1] == 'f')
                continue;

            // Prefer placing a bucket on the right
            if (i + 1 < arr.length && arr[i + 1] == '.') {
                arr[i + 1] = 'f';
                count++;
            }

            // Otherwise, try placing a bucket on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'f';
                count++;
            }

            // No valid position for a bucket
            else {
                return -1;
            }
        }

        return count;
    }
}
