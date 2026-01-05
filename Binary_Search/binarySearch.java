//You are given an integer array 'A' of size 'N',
//sorted in non-decreasing order. You are also given an integer 'target'.
//Your task is to write a function to search for 'target' in the array 'A'.
//If it exists, return its index in 0-based indexing. If 'target' is not present in the array 'A'
//        return -1.
//
//Sample Input 1:
//        7
//        1 3 7 9 11 12 45
//        3
//Sample Output 1:
//        1
//Explanation of sample output 1:
//nums = [1, 3, 7, 9, 11, 12, 45],
//The index of element '3' is 1.
//Hence, the answer is '1'.

public static int binarySearch(int n, int[]arr, int target){
    int low = 0;
    int high = arr.length-1;

    while(low<=high){
        int mid = (low+high)/2;
        if(arr[mid]==target){
            return mid;
        }
        if(arr[mid]>target){
            high=mid-1;
        }
        else{
            low=mid+1;
        }
    }
}



public static void main(String[] args) {

    int n = 7;
    int [] arr = [1, 3, 7, 9, 11, 12, 45];
    int target = 3;
    int ans = binarySearch(n,arr,target);
    System.out.println(ans);

}