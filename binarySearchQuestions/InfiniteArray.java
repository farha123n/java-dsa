package binarySearchQuestions;

public class InfiniteArray {
    public static void main(String[] args) {

    }
    static int ans( int[] arr,int target){
        int start=0;
        int end=1;
        while(arr[target]>arr[end]){
           int newStart=end+1;
            end=end+(end-start+1)*2;
            start=newStart;

        }
        return infiniteArray(arr,target,start,end);
    }

    static int infiniteArray(int[] array,int target,int start,int end){

        while(start<=end){
            int mid=start+(end-start)/2;
            if(target<array[mid]){
                end=mid-1;
            }
            else if(target>array[mid]){
                start=mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
}
