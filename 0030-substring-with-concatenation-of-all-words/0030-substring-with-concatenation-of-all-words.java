class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        int size = words[0].length();
        int n = words.length;
        HashMap<String, Integer> hm = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            hm.put(words[i], hm.getOrDefault(words[i], 0) + 1);
        }
        for(int i=0;i<size;i++){
            int left = i;
            int count = 0;
            HashMap<String,Integer> innerMap = new HashMap<>();
            for(int j = i ;j+size<=s.length();j+=size){
                String curr = s.substring(j,j+size);
                if(hm.containsKey(curr)){
                    innerMap.put(curr, innerMap.getOrDefault(curr, 0) + 1);
                    count++;
                    while(innerMap.get(curr) > hm.get(curr)){
                        String leftWord = s.substring(left,left+size);
                        innerMap.put(leftWord,innerMap.get(leftWord)-1);
                        left+=size;
                        count--;
                    }
                    if(count == n){
                        result.add(left);
                        String leftWord = s.substring(left,left+size);
                        innerMap.put(leftWord,innerMap.get(leftWord)-1);
                        count--;
                        left+=size;
                    }
                }
                else{
                    innerMap.clear();
                    count=0;
                    left = j + size;
                }
            }
        }
        return result;
    }
}