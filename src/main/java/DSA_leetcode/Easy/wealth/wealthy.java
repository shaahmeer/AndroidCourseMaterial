package DSA_leetcode.Easy.wealth;

import java.util.Arrays;

public class wealthy {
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
        wealthy wealthy = new wealthy();
        wealthy.maximumWealth(new int[][]{
                {1, 2, 3},
                {1, 3, 4}
        });
    }
}
