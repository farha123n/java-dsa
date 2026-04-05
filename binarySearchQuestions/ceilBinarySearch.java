package binarySearchQuestions;

public class ceilBinarySearch {
    public static void main(String[] args) {
        System.out.println("hff");
   int[] arr={1,2,5,8,9,13,14,16};
   int result=binarySearchCeillingElement(arr,15);
        System.out.println(arr[result]);
    }
    static int binarySearchCeillingElement(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start +(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
            if(start >= arr.length){
                return -1; // no ceiling exists
            }
        }
        return start;
    }
}
