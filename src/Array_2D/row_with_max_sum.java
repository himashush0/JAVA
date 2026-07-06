package Array_2D;

public class row_with_max_sum {
    static void main() {
        int [][] arr = {{7 , 8 , 9 , 5} , {4 , 7 , 5 , 80} , {3 , 6 , 8 , 5 }};
        int maxsum = Integer.MIN_VALUE;
        int row = -1;
        for(int i = 0; i < arr.length; i++){
            int sum = 0;
            for(int j = 0; j < arr[0].length; j++){
                sum += arr[i][j];
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
//            maxsum = Math.max(maxsum , sum);
            if(maxsum < sum ){
                maxsum = sum;
                row = i;
            }

        }
        System.out.println("row no :- "+row + " " +":: sum is :- " + maxsum);
    }
}
