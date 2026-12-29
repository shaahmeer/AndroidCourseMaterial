package AndroidCourse.Lesson6.bubblesort;
//
public class Bubblesort {
    public boolean sort(int[] array){
        int temp = 0;


        for(int i = array.length-1; i<0; i--){
            boolean b = false;

            for (int j = 0; j<i; j++){
                if(array[i] < array[i+1]){
                    temp = array[i];
                    array[i] = array[+1];
                    array[+1] = temp;
                    b = true;
                }

            }
        }

        return false;
    }

    static void main() {
        Bubblesort b = new Bubblesort();
        System.out.println( b.sort(new int[]{1,2,3,4,5}));
    }
}