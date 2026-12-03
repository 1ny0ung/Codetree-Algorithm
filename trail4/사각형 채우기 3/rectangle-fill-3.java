import java.util.*;
import java.io.*;

public class Main {
    static int n;
    static int MOD = 1000000007;
    static long[] filled;
    static long fillSquare(int n){
        if (n == 0) {
            filled[n] = 1;
        }
        else if(n == 1){
            filled[n] = 2;
        }
        else if(n == 2){
            filled[n] = 7;
        }
        else if(filled[n] == -1){
            filled[n] = (fillSquare(n-2) * 3 + fillSquare(n-1) * 2) % MOD;
            for(int i = 0; i <= n-3; i++){
                filled[n] = (filled[n] + 2 * fillSquare(i)) % MOD;
            }
        }
        return filled[n];
    }
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        filled = new long[n+1];
        Arrays.fill(filled, -1);
        System.out.println(fillSquare(n));
    }
}