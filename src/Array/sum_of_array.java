package Array;
//Sum of array elements
public class sum_of_array {
    static void main() {
//        int [] arr = {4,5,7,8,60};
//        int sum = 0;
//
//        for(int i = 0; i < arr.length; i++){
//            sum += arr[i];
//        }
//        System.out.println("Sum of Array elements : " + sum);


//        Product of Array elements

        int [] arr = {4,5,7,8,60};
        int product = 1;

        for(int i = 0; i < arr.length; i++){
            product *= arr[i];
        }
        System.out.println("Product of Array elements : " + product);
    }
}
