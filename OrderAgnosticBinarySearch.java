public class OrderAgnosticBinarySearch {
    public static void main(String[] args) {

    }
    static int OrderAgnosticBinarySearch(int[] arr,int target) {
        int s = 0;
        int end = arr.length;
        boolean isAsc;
        if (arr[s] < arr[end]) {
            isAsc = true;
        } else {
            isAsc = false;
        }
        while (s <= end) {
            int mid = s + (end - s) / 2;
            if (arr[mid] < target) {

            }
            if (isAsc) {
                if (target < arr[mid]) {
                    end = mid - 1;
                } else if (target > arr[mid]) {
                    s = mid + 1;
                }
            } else {
                if (target > arr[mid]) {
                    end = mid - 1;
                } else if (target < arr[mid]) {
                    s = mid + 1;
                }
            }


        }
return -1;
    }
}
