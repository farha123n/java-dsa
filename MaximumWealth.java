public class MaximumWealth {
    public static void main(String[] args) {

    }
    static int maxWealth(int[][] accounts){
        int maxWealth=0;
        for(int person=0;person< accounts.length;person++){
            int sum=0;
            for (int account = 0; account <accounts[person].length ; account++) {
                  sum+=accounts[person][account];
            }
            if(sum>maxWealth)
                maxWealth=sum;
        }
        return maxWealth;
        
    }
}
