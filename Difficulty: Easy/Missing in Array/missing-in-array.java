class Solution {
    int missingNum(int arr[]) {
        // code here
        int n=arr.length;
        
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        for (int i = 1; i <= n; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }

        return n+1;
    }
}