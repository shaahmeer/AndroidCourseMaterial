package AndroidCourse.lesson5.classwork.negative;
//
public class Negativemethod {
    public static void replaceNegative() {

        int[] arr= new int[]{-1,2,-1,2};

        for (int i = 0; i < arr.length; i++) {


            if (arr[i] < 0) {
                arr[i] = 0;
            }
            System.out.println(arr[i]);
        }

    }
}
