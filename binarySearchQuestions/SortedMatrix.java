package binarySearchQuestions;

import java.util.Arrays;

public class SortedMatrix {
    public static void main(String[] args) {
   int[][] arr= {
           {1,2,3},{4,5,6},{7,8,9}
   };
        System.out.println(Arrays.toString(search(arr,3)));
    }
    static int[] binarySearch(int[][] matrix,int row,int start, int end,int target){
        while(start<=end){
            int mid=start+(end-start)/2;
            if(matrix[row][mid]==target){
                return new int[]{row,mid};
            }
            if(matrix[row][mid]>target){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return new int[]{-1,-1};
    }
    static int[] search(int[][] matrix,int target){
        int rows= matrix.length;
        int col=matrix[0].length;
        int rStart=0;
        int rEnd=rows-1;
        int cMid=col/2;
        if(rows==1){
            return binarySearch(matrix,0,0,col-1,target);
        }
        while(rStart<rEnd-1){
            int mid=rStart+(rEnd-rStart)/2;
            if(matrix[mid][cMid]==target){
                return new int[]{mid,cMid};
            } else if (matrix[mid][cMid]<target) {
                rStart=mid;
            }

            else{
                rEnd=mid;
            }
        }
        if(matrix[rStart][cMid]==target) {
          return new int[]{rStart,cMid};
        }
        if(matrix[rStart+1][cMid]==target){
            return new int[]{rStart+1,cMid};
        }
        if (target <= matrix[rStart][cMid - 1]) {
            return binarySearch(matrix, rStart, 0, cMid - 1, target);
        }

        if (target >= matrix[rStart][cMid + 1] && target <= matrix[rStart][col - 1]) {
            return binarySearch(matrix, rStart, cMid + 1, col - 1, target);
        }

        if (target <= matrix[rStart + 1][cMid - 1]) {
            return binarySearch(matrix, rStart + 1, 0, cMid - 1, target);
        }

        return binarySearch(matrix, rStart + 1, cMid + 1, col - 1, target);

    }
}
