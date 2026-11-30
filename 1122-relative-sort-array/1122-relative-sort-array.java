
class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        int[] freq = new int[1001];

        // Step 1: Count frequency of elements in arr1
        for (int num : arr1) {
            freq[num]++;
        }

        int index = 0;

        // Step 2: Place elements according to arr2 order
        for (int num : arr2) {
            while (freq[num] > 0) {
                arr1[index] = num;
                index++;
                freq[num]--;
            }
        }

        // Step 3: Place remaining elements in sorted order
        for (int i = 0; i < freq.length; i++) {
            while (freq[i] > 0) {
                arr1[index] = i;
                index++;
                freq[i]--;
            }
        }

        return arr1;
    }
}
