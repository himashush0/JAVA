package Array_2D;

public class Transpose_matrix {
    static void print(int [][] arr) {
        for(int [] a : arr){
            for(int ele : a){
                System.out.print(ele + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void main() {
        int [][] arr ={{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(":: Before Swap transpose :: ");
        print(arr);
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < i; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        System.out.println(":: After transpose :: ");
            print(arr);
     }
}
