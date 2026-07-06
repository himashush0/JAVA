package Array;

public class reverse_array {
    static void main() {
        int [] arr = {4 , 5 , 8 , 9 , 3, 8};
        int l = 0;
        int r = arr.length - 1;

//  reverse krne le liye

        while( l < r ){
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;

            l++;
            r--;
        }
//  print krane ke liye for loop ka use krte hai ||

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
