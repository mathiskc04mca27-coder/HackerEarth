import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      
        if (sc.hasNextInt()) {
            int t = sc.nextInt(); 

            while (t-- > 0) {
                int l = sc.nextInt(); 
                int[] x = new int[l];
                long totalSum = 0;

                
                for (int i = 0; i < l; i++) {
                    x[i] = sc.nextInt();
                    totalSum += x[i];
                }

                if (findEquilibrium(x, totalSum)) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
        }
        sc.close();
    }

    
    private static boolean findEquilibrium(int[] arr, long totalSum) {
        long leftSum = 0;

        for (int i = 0; i < arr.length; i++) {
            
            long rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum) {
                return true;
            }

            
            leftSum += arr[i];
        }

        return false;
    }
}
