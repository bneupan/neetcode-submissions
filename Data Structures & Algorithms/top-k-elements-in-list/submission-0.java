class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //test data
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            } else{
                    map.put(nums[i],1);
                }
            }
            System.out.println(map);
           List<Integer> keyList = new ArrayList<>(map.keySet());
           System.out.println(keyList);

           keyList.sort((a,b)-> map.get(b)-map.get(a));

           System.out.println("after sort" + keyList);

           int [] result = new int [k];

           for (int i = 0; i<k;i++){
            result[i] = keyList.get(i);
           }

           System.out.println(Arrays.toString(result));


           return result;
    }
        
    }

