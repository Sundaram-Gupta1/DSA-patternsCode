
package Pattern;

import java.util.Scanner;

public class PatternThirteen {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 0;i<n;i++){
            int icj = 1;
            for(int j = 0;j <= i; j++){
                System.out.print(icj + "\t");
                int icjpl = icj * (i - j)/(j+1);
                icj = icjpl;
            }
            System.out.println();
        }

    }
}
