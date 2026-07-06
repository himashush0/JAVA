package sorting;

public class Merge_sort {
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
        merge(a,b,arr);

    }

    //to sort and merge all sub array into array and give output .

    static void merge(int []a , int []b , int []c) {
        int i = 0 , j = 0 , k = 0;
        while(i < a.length && j < b.length) {
            if (a[i] <= b[j])
                c[k++] = a[i++];
            else c[k++] = b[j++];
        }
        while
            (i<a.length) c[k++] = a[i++];
        while
            (j<b.length) c[k++] = b[j++];

    }
}
