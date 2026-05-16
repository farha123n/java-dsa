package pattern;

public class pattern1 {
    public static void main(String[] args) {
      pattern11(4);
      patter2(4);
      pattern3(4);
    }
    static void pattern11(int n){
        for (int row = 1; row <= n;row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println("");
        }
    }
    static void patter2(int n){
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n -row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern3(int n){
        for (int row = 0; row < 2*n; row++) {
            int totalColsInRow= (row>n)?2*n-row:row;
            int totalSpace=n-totalColsInRow;
            for (int col = 0; col < totalSpace; col++) {
                System.out.print(" ");
            }
            for (int col = 0; col < totalColsInRow; col++) {
                System.out.print("* ");

            }
            System.out.println();
        }
    }

}
