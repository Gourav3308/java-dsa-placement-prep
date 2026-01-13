class Solution {

public static int majorityElement(int[] nums) {

        int freq=0;
        int ans=0;
        int n=nums.length/2;
        for(int i=0;i<nums.length;i++){
        if(freq==0)
            ans=nums[i];
        

        if(ans==nums[i])
            freq++;
      
        else
            freq--;
        
}
    int count = 0;
    for (int num : nums) {
        if (num == ans) count++;
    }

    return (count > nums.length / 2) ? ans : -1;
          
    }
  
public static void main(String[] args){

int [] nums={7,8,7,7,2,5,8};

System.out.println(majorityElement(nums));
    
}
   }