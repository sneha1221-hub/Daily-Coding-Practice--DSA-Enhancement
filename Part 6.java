public class Demo{
    public static void main(String[] args){
        int[]sales={100,200,300,400,500};
        int end=3;
        int sum = 0;
        for(int start=1; start<=end;start++){
            sum += sales[start];
        }
        System.out.println(sum);
    }
}
