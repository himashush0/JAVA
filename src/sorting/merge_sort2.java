package sorting;

public class merge_sort2 {
    static void main() {
        int [] arr = {5,2,8,4,1,6,7,5};
        mergesort(arr);
        for(int ele : arr) System.out.print(ele + " ");
    }

    private static void mergesort(int[] arr) {
        int n = arr.length;
        if (n==1) return;

        // to divide array into two equal parts.

        int [] a = new int [n/2];
        int []b = new int [n-n/2];


        //sort all array .

        int index = 0;
        for(int i = 0; i < a.length; i++)
            a[i] = arr[index++];
        for(int i = 0; i < b.length; i++)
            b[i] = arr[index++];

        mergesort(a);
        mergesort(b);
//        merge(a,b,arr);

    }
}
