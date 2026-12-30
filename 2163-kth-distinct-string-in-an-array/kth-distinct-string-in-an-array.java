class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashSet<String> index1 = new LinkedHashSet<>();
        HashSet<String> index2 = new HashSet<>();
        for (String s : arr) {
            if (index2.contains(s)) {
                continue;
            }
            if (index1.contains(s)) {
                index1.remove(s);
                index2.add(s);
            } else {
                index1.add(s);
            }
        }
        if (index1.size() < k) {
            return "";
        }
        int count = 0;
        for (String s : index1) {
            count++;
            if (count == k) {
                return s;
            }
        }
        return "";
    }
}