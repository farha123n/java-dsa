public class LinearSearch {
    public static void main(String[] args) {
     int[] num={1,35,63,432,74,75};
    int target=4;
    int ans=LinearSearch(num,target);
        System.out.println(ans);
    }
    static int LinearSearch(int[] arr,int target){
         if(arr.length==0){
             return -1;
         }
        for (int index = 0; index < arr.length; index++) {
            if(target==arr[index]){
                return index;
            }
        }
        return -1;
    }
}
