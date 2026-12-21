package DSA_leetcode.Easy.evenoddsarray;

public class EvenOdds {
    public int findNumbers(int[] num) {
        int total = 0;
       for(int number : num){
//           int count = String.valueOf(number).length();
           if(number % 2 ==0){

               System.out.println(number + " is even");
               total++;
           } else {
               System.out.println(number + " is odd");
           }



       }
        return total;
    }

    public static void main(String[] args) {
        EvenOdds evenOdds = new EvenOdds();
        System.out.println(evenOdds.findNumbers(new int[]{1,2,3,4,5}));

    }
}
