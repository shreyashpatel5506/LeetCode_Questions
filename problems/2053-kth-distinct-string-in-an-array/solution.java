class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for(String str : arr) map.put(str, map.getOrDefault(str,0)+1);
        int c=0;
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])>1) continue;
            else{
                c++;
                if(c==k) return arr[i];
            }
        }
    return "";
    }
}