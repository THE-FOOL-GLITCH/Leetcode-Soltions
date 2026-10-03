class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean[] arr = new boolean[26];
        char[] chara = sentence.toCharArray();
        for(int i = 0;i<chara.length;i++){
            int index = chara[i] - 'a';
            arr[index] = true;
        }
        for(int i = 0;i<arr.length;i++){
            if(arr[i]==false){
                return false;
            }
        }
        return true;
    }
}