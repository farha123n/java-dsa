package binarySearchQuestions;

public class firstAndLastOccurance {
    public static void main(String[] args) {

    }


    static int firstOccurance(int[] arr, int target) {
        int start = 0;
        int end = arr.length;
        int result = -1;
        while(start<=end){
            int mid=start+(end-start)/2;
              if(arr[mid]==target){
                  result=mid;
                  end=mid-1;
              }
              else if(arr[mid]<target){
                  start=mid+1;
              }
              else{
                  end=end-1;
              }
        }
return result;

    }
    static int lastOccurance(int[] arr, int target) {
        int start = 0;
        int end = arr.length;
        int result = -1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                result=mid;
                start=mid+1;
            }
            else if(arr[mid]<target){
                start=mid+1;
            }
            else{
                end=end-1;
            }
        }
        return result;

    }
}


