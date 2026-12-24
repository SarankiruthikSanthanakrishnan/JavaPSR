package Day4;

public class Fibbonacci {

int fibbo(int n){

  if(n==0){
    return 0;
  }
  else if(n==1){
    return 1;
  }
  else{
    return fibbo(n-1)+fibbo(n-2);
  }
}
    public static void main(String[]args){

    int n = 10;
    Fibbonacci f = new Fibbonacci();
    for(int i=0;i<n;i++){
    System.out.print(f.fibbo(i)+" ");
    }

    }
}


/*
 0 - 0
 1 - 1
 2 - 1 + 0 =1
 3 - 1 + 1 = 2
 4  - 2 + 1 = 3
 5 - 3 + 2 = 5


*/
