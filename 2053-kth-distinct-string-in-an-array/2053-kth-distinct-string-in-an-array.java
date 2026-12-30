class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String n : arr)
          map.put(n,map.getOrDefault(n,0)+1);
        for(String ele : arr){
            if(map.get(ele) == 1)
              k--;
            if(k == 0 )
              return ele;  
        }  
        return "";
    }
}