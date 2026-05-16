package Sorting;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr={1,3,4,2,5};
        boolean swap;
        for (int i = 0; i < arr.length; i++) {
            swap=false;
            for(int j=1;j< arr.length-i;j++){
                if(arr[j]<arr[j-1]){
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                    swap=true;
                }
            }
            if(!swap){
                break;
            }
        }
        for (int i = 0; i < arr.length ; i++) {
            System.out.println(arr[i]);
        }
    }
}
