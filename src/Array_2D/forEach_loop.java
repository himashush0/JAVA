package Array_2D;

public class forEach_loop {
    static void main() {
        int [][] arr = {{7 , 8 , 9 , 5} , {4 , 7 , 5 , 8} , {3 , 6 , 8 , 5 }};
        for(int i = 0; i < arr.length; i++){
            for(int ele : arr[i]){
                System.out.print(ele + " ");
            }
            System.out.println();
        }
    }
}
