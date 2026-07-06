package sorting;

public class bubble_sort {
    static void arrayprint(int[] arr) {
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
    static void main() {
        int[] arr = {5 ,0 , 6, 0, 8 , 0 , -7 , -2 ,3};
        int n = arr.length;
        System.out.print("Before sort : ");
        arrayprint(arr);

        for(int i = 0; i < n -1 ; i++) {
            int swaps = 0;

//            for (int j = 0; j < n - 1 - i; j++) {
//  For increasing order
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                    swaps++ ;
//                }
//            }

            for (int j = 0; j < n - 1 - i; j++) {
//for decreasing order
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j+1];
                    arr[j+1] = arr[j ];
                    arr[j ] = temp;
                    swaps++ ;
                }
            }
            if(swaps == 0) break;
        }
        System.out.print("After sort :  " );
        arrayprint(arr);
    }
}
