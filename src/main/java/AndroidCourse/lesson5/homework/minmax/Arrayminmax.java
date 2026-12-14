package AndroidCourse.lesson5.homework.minmax;
//
public  class Arrayminmax {
    public void minmax() {
        int[] array = {1, 2, 3, 4, 5};
        int min = array[0];
        int max = array[0];
        int temp = 0;
        for (int i = 1; i < array.length; i++) {
            temp = array[i];
            if (min > temp) {
                min = temp;
            }
            if(max<temp){
                max=temp;

            }

        }
        System.out.println(min);
        System.out.println(max);

    }


    public static void main(String[] args) {
        Arrayminmax arrayminmax = new Arrayminmax();
        arrayminmax.minmax();
    }

}