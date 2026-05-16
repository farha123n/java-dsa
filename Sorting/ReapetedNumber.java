package Sorting;

import java.util.Arrays;

public class ReapetedNumber {

    public static void main(String[] args) {
       int[] arr={5,4,1,1,2,3};
       cyclicSort(arr);


        for (int index = 0; index < arr.length; index++) {

            if (arr[index] != index + 1) {

                System.out.println("Repeated number: " + arr[index]);
                break;
            }
        }
    }
    public static void cyclicSort(int[] arr){
        int i=0;
        while(i<arr.length){
         int correctIndex=arr[i]-1;
            if(arr[i]!=arr[correctIndex]){
                swap(arr,i,correctIndex);
            }
            else {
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
