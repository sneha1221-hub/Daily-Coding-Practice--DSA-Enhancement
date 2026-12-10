import java.util.Arrays;
public class Demo{
    public static void main(String[] args){
        int[] sales= {100,200,300,400,500};
        int n = sales.length;

        long[]prefix = new long[n];
        prefix[0]= sales[0];
        for(int i=1;i<=n-1;i++){
            prefix[i]=prefix[i-1]+sales[i];
        }
        System.out.println(Arrays.toString(prefix));
        System.out.println(prefix[2]);
        
    }
}
