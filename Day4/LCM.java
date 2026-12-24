package Day4;

public class LCM {

    public static int findGcd(int a, int b){
        int gcd=0;
        int min = Math.min(a,b);
        for(int i=1;i<=min;i++){
            if(a%i==0 && b%i==0){
                gcd=i;
            }
        }

        return gcd;
    }
    public static void main(String[] args){
        int a=12;
        int b=18;

        System.out.print("GCD is "+findGcd(a,b));
    }

}


/*
12,18

2| 12 , 18
3| 6 , 9
3| 2, 3
2| 2,1
 | 1, 1


 LCM = 2 x 3 x 3 x 2 = 36;


 Math.max(a,b);


 */
