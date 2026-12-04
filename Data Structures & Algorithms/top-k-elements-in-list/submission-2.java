class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num,0)+1);
        }
        int arr[] = new int[map.size()];
        int pos = 0;
        for(int i: map.values()){
            arr[pos++] = i;
        }
        Arrays.sort(arr);
        int result[] = new int[k];
        int temp = 0;
        for(int i=arr.length-1;i>=0 && temp<k;i--){
            int target = arr[i];
            for(Map.Entry<Integer,Integer> em : map.entrySet()){
                if(em.getValue() == target){
                    result[temp++] = em.getKey();
                    map.remove(em.getKey());
                    break;
                }
            }
            // Iterator<Map.Entry<Integer,Integer>> it = map.entrySet().iterator();
            // while(it.hasNext()){
            //     Map.Entry<Integer,Integer> em = it.next();
            //     if(em.getValue() == target){
            //         result[temp++] = em.getKey();
            //         it.remove();
            //         break;
            //     }
            // }
        }
        return result;
    }
}
