class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        s = s.replaceAll("[^a-z0-9]", "");
        s = s.replace(" ", "");
        char[] arr = s.toCharArray();
        char[] rev = new char[arr.length];
         for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }
        return Arrays.equals(arr, rev);
}
}