import java.util.*;
public class New_Year_Cake {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        long n=sc.nextLong();


        for(long i=1;i<=n; i++){
            long a=sc.nextInt();
            long b=sc.nextInt();
        
            System.out.println(Math.max(possibleLayers(a,b,true),possibleLayers(a,b,false)));

        }

    }

    private static int possibleLayers(long a,long b, boolean startWhite){

        int layers=0;
        long size=1;
        boolean isWhite=startWhite;

        while(true){
            if(isWhite){
                if(a<size){
                    break;
                }

                a-=size;
            }else{
                if(b<size){
                    break;
                }

                b-=size;
            }
            layers++;
            size*=2;
            isWhite=!isWhite;
        }

        return layers;
    }
}