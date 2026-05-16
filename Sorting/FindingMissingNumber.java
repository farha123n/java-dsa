package Sorting;

import java.util.Arrays;

public class FindingMissingNumber {
    public static void main(String[] args) {
        int[] arr={4,2,1,0};
        cycleSort(arr);
        System.out.println(Arrays.toString(arr));
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=i){
                System.out.println(i);
            }
        }
    }
    static void cycleSort(int[] arr){
        int i=0;
        while(i< arr.length){
            int correctIndex=arr[i];

            if(arr[i]<arr.length && arr[i]!=arr[correctIndex]){
               swap(arr,i,correctIndex);
            }
            else{
                i++;
            }
        }
    }
    static void swap(int[] arr,int first,int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;

    }
}
