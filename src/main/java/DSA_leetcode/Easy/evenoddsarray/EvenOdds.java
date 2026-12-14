package DSA_leetcode.Easy.evenoddsarray;

public class EvenOdds {
    public int findNumbers(int[] num) {
        int total = 0;
       for(int number : num){
           int count = String.valueOf(number).length();
           if(count % 2 ==0){
               total++;
           }
           System.out.println(total);
       }
        return total;
    }

    public static void main(String[] args) {
        EvenOdds evenOdds = new EvenOdds();
        evenOdds.findNumbers(new int[]{1,2,3,4,5});

    }
}
