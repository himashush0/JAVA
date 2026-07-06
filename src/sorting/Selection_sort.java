package sorting;

public class Selection_sort {
    static void arrayprint(int[] arr) {
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
    static void main() {
        int[] arr = {5 ,0 , 6, 0, 8 , 0 , -7 , -2 ,3};
//        int min = arr[0];
        int n = arr.length;

        System.out.print("Before sorting : ");
        arrayprint(arr);
        for(int i = 0 ; i < n-1; i++){
            int min = Integer.MAX_VALUE;
            int mindex = 0;

            for(int j = i; j < n; j++){
                if(min > arr[j] ){
                    min = arr[j];
                    mindex = j;
                }
            }

          //  swap
            int temp = arr[i];
            arr[i] = arr[mindex];
            arr[mindex] = temp;

        }
        System.out.print("After sorting : ");
        arrayprint(arr);
    }
}
