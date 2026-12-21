package AndroidCourse.lesson5.homework.evenodds;
//EvenOdds Array//
public class EvenOdds {
    public void check(){
        int[] arr = new int[0];
        arr= new int[]{1, 2, 3, 4, 5};
        int[] temp = new int[arr.length];
        for (int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
            if(arr[i]%2==0){
                temp[i] = arr[i];
                System.out.println("array is even ");
            }else {
                System.out.println("array is oddd");
            }
        }

    }

    public static void main(String[] args) {
        EvenOdds evenOdds = new EvenOdds();
        evenOdds.check();

    }
}


