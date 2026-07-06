package sorting;

public class Insertion_sort {

//    static void arrayprint(int []arr ) {
//        for ( int ele : arr){
//            System.out.print(ele + " ");
//        }
//        System.out.println();
//    }
    static void main() {
        int arr[] = {4, 8, 78, 45, 14, 6, 47};
        int n = arr.length;
        for(int i = 1; i < n; i++){
            int j = i;
            while(j > 0 && arr[j] < arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = arr[j];
                j--;

            }
        }
//        arrayprint(arr);
        for ( int ele : arr){
            System.out.print(ele + " ");
        }
    }
}
