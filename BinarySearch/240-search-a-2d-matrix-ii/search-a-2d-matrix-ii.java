class Solution {
    public  boolean search(int []arr, int target){
        int s=0;
        int e = arr.length-1;
        while(s<=e){
            int mid = s+(e-s)/2;
            if(arr[mid]==target){
                return true;
            }
            else if(arr[mid]<target){
                s= mid+1;
            }
            else{
                e = mid-1;
            }
        }
        return false;
    }
    public boolean searchMatrix(int[][] matrix, int target) {
         for(int i=0; i<matrix.length;i++){
            if(search(matrix[i],target)){
                return true;
            }
         }
         return false;
    }
}