package Sorting;

import java.util.Arrays;

public class Selection {
    public static void main(String[] args) {
        int[] arr={4,5,1,2,3};
        for (int i = 0; i < arr.length ; i++) {
          int last= arr.length-i-1;
          int maxIndex=getMax(arr,0,last);
          swap(arr,maxIndex,last);
        }
        System.out.println(Arrays.toString(arr));
    }
    static void swap(int[] arr,int first,int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
    static int getMax(int[] arr,int start,int last){
        int max=start;
        for (int i = start; i <last ; i++) {
          if (arr[max]<arr[i]) {
          max=i;
          }

        }
        return max;
    }
}
