package binarySearchQuestions;

public class Mountain {
    public static void main(String[] args) {
     int[] arr={0,1,3,4,3,2,1};
      int result=searchInMountain(arr,2);
        System.out.println(result);
    }
    static int searchInMountain(int[] arr,int target){
       int peak=peakMountain(arr);
       int result=infiniteArray(arr,target,0,peak);
       if(result==-1){
           result=infiniteArray2(arr,target,peak+1,arr.length-1);
       }
       return result;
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
    static int infiniteArray2(int[] array,int target,int start,int end){

        while(start<=end){
            int mid=start+(end-start)/2;
            if(target>array[mid]){
                end=mid-1;
            }
            else if(target<array[mid]){
                start=mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
    static int peakMountain(int[] arr){
        int start=0;
        int end=arr.length-1;
        int mid=-1;
        while(start<end){
             mid=start+(end-start)/2;;
            if(arr[mid]>arr[mid+1]){
                end=mid;
            }
            else if(arr[mid]<arr[mid+1]){
                start=mid+1;
            }


        }
        return start;
    }
}
