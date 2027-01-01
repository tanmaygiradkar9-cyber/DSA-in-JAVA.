class Solution {
    public  boolean containsDuplicate(int[] nums){ 
        

    // HashSet<Integer> map=new HashSet<>();

    //     for(int i=0;i<nums.length;i++){

    //         if(!map.add(nums[i])){
    //             return true;
    //         }
    //         // map.put(nums[i],i);
    //     }
    //     return false;
        
        
    // }

    HashSet<Integer> map=new HashSet<>();
    for(int i=0;i<nums.length;i++){
    if(!map.add(nums[i])){

     return true;
       }
    }
     return false;

    // Arrays.sort(nums[i]);
    // for(int i=0;i<nums.length-1;i++){
    //     if(nums[i]==nums[i-1]){
    //         return true;
    //     }

    // }
    // return false;
 }
}