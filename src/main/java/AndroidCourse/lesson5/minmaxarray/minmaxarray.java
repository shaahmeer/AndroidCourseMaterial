package AndroidCourse.lesson5.minmaxarray;

public class minmaxarray {
    public void  minmaxarray(int[] array){
        int min = array[0];
        int max = array[0];
        int number =0;
        for(int i=1; i<array.length; i++){
            number = array[i];
             if(number < min){
                 min = number;
             }
             if(number>max){
                 max =number;
             }
        }
        System.out.println("min"+min);
        System.out.println("max"+max);
    }
}
