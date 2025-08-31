import java.util.*;
public class Main {
  public static void main(String[] args) {
    int N=18;
    for(i=2; i*i <=N; i++){
      while(N % i==0) {
        System.out.print(i+ " ");
        N=N/i;
      }
    }
    if(N>1) {
      System.out.print(N);
    }
  }
}
