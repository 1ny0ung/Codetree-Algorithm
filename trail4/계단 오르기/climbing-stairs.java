import java.util.*;
import java.io.*;

public class Main {
    static int n;
    static int[] stairs;
    static int stairHop(int n){
        if(n == 1){
            stairs[n] = 0;
        }
        else if(n == 2 || n == 3){
            stairs[n] = 1;
        }
        else if(stairs[n] == -1){
            stairs[n] = (stairHop(n-2) + stairHop(n-3)) % 10007;
        }
        return stairs[n];
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        stairs = new int[n+1];
        Arrays.fill(stairs, -1);
        System.out.println(stairHop(n));
    }
}