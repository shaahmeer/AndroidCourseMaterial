package AndroidCourse.lesson5.classwork.minmaxarray;
//
public class Minmaxarray {
    public void  minmaxarray(){
        int[] array = {1,2,3,4,5};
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


   public static void main(String[] args) {
        Minmaxarray minmaxarray = new Minmaxarray();
        minmaxarray.minmaxarray();
    }
}
