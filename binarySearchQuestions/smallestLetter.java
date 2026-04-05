package binarySearchQuestions;

public class smallestLetter {

    public static void main(String[] args) {
  char[] arr={'c','d','g','j'};
  char target='i';
  int result=binarySearchSmallestletter(arr,target);
        System.out.println(result);
    }
    static int binarySearchSmallestletter(char[] arr,char target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start +(end-start)/2;

            if(arr[mid]<=target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }

        }
        return start%arr.length;
    }
}
