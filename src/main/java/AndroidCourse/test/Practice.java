package AndroidCourse.test;

import java.util.Arrays;

public class Practice {


    public static void main(String[] args) {
        int[] arr = new int[]{2, 1, 3, 5, 4};
        int temp = 0;
        int left =0;
        int right = 0;


        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                 left = j;
                 right = j + 1;
            if (left < right) {
            temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left--;
            right++;

        }


            }


        }


    }
}

//if (temp % 2 == 0) {
//                System.out.println("this is always even : " + temp);
//            } else
//                {
//                    System.out.println("this is alway odd : " + temp);
//                }
//            }