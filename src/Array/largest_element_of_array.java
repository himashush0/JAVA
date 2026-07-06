package Array;

public class largest_element_of_array {
    static void main() {
        int []arr = {4,8,2,5,78,68,55,98,45,50};
//        int max = Integer.MIN_VALUE;
        int max = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] < max) /* agar present element previous element se bada rhega to ye previous element  ko replace kr dega */
                max = arr[i];
        }
        System.out.println("Maximum element : "+ max);
    }
}
