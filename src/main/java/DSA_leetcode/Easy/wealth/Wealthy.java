package DSA_leetcode.Easy.wealth;

public class Wealthy {
    public int[] maximumWealth(int[][] accounts) {

       int maxwealth = 0;
        for(int i =0; i<accounts.length; i++){
            int wealth =0;
            for (int j=0; j< accounts[i].length; j++){
                wealth = accounts[i][j];
            }
            if(maxwealth<wealth){
                maxwealth = wealth;
            }

        }
        System.out.println(maxwealth);

        return new int[]{maxwealth};

    }

    public static void main(String[] args) {
        Wealthy wealthy = new Wealthy();
        wealthy.maximumWealth(new int[][]{
                {1, 2, 3},
                {1, 3, 4}
        });
    }
}
