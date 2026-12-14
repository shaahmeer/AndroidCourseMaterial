package AndroidCourse.lesson5.homework.Palindrome;
//
public class ArrayPalindrome {
    public void palidromarray(){
        int[] arr = {1,2,3};
        int[] palindrome = new int[arr.length];
        for (int i =0; i < arr.length; i++){
            palindrome[i] = arr[arr.length - 1 - i];
        }
        System.out.println(java.util.Arrays.toString(palindrome));
    }

    public static void main(String[] args) {
        ArrayPalindrome arrayPalindrome= new ArrayPalindrome();
        arrayPalindrome.palidromarray();
    }
}
