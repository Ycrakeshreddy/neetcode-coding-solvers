class Solution {
    public int[] getConcatenation(int[] nums) {

     int l = nums.length;
     int n = l*2;
     int arr[] = new int[n];

     for(int i =0;i<l;i++){

        arr[i] = nums[i];
        arr[i+l] = nums[i];
        
     }
        return arr;
        
    }
}