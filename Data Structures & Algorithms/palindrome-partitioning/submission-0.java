class Solution {
    public List<List<String>> partition(String s) {

        List<List<String>> res = new ArrayList<>();
        dfs(s, res, new ArrayList<>());
        
        return res;
    }

    private void dfs(String s, List<List<String>> res, List<String> path) {

        if (s.length() == 0) {

            res.add(new ArrayList<>(path));
        }

        for (int i = 0; i < s.length(); i++) {

            String leftPartition = s.substring(0, i + 1);
            String rightPartition = s.substring(i+1, s.length());

            if (isPalindrome(leftPartition)) {

                path.add(leftPartition);
                dfs(rightPartition, res, path);
                path.remove(path.size() -1);
            }
        }
    }

    private boolean isPalindrome(String str) {

        int l = 0; int r = str.length()-1;

        while (l < r) {

            if (str.charAt(l) != str.charAt(r)) return false;

            l++;
            r--;
        }

        return true;
    }

}
