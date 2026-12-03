import java.util.*;
import java.io.*;

public class Main {
    static int n;
    static int[] filled;
    static int fillSquare(int n){
        if(n == 1){
            filled[n] = 1;
        }
        else if(n == 2){
            filled[n] = 2;
        }
        else if(filled[n] == -1){
            filled[n] = (fillSquare(n-2) + fillSquare(n-1)) % 10007;
        }
        return filled[n];
    }
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        filled = new int[n+1];
        Arrays.fill(filled, -1);
        System.out.println(fillSquare(n));
    }
}