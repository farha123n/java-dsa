public class BinarySearch {
    public static void main(String[] args) {
 int [] arr={-6,-7,-4,2,3,4,16,22,82};
        System.out.println(binarySearch(arr,22));
    }
    static int binarySearch(int[] array,int target){
        int start=0;
        int end=array.length-1;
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
