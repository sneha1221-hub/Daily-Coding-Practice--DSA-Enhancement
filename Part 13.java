//SLIDING WINDOW
public class Main{
    public static void main(String[] args){
        int[] arr = {100, 200, 300, 400, 600, 900};
        int target = 1900;

        for (int i = 0; i <= arr.length - 3; i++) {
            int sum = arr[i] + arr[i+1] + arr[i+2];

            if (sum == target) {
                System.out.print(arr[i] + " " + arr[i+1] + " " + arr[i+2]);
            }
        }
        }
    }