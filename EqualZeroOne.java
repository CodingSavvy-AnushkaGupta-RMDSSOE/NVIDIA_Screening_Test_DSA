import java.util.HashMap;

public class EqualZeroOne{
    public static void main(String[] args) {
        int[] arr={0,1,0,1,1,0,0};
        int result=Fun(arr);
        System.out.println((result));
    }
    public static int Fun(int[] arr){
        //convert 0 into -1 and 1 as +1 now add give sum and max subrarray having  sum 0
        HashMap<Integer , Integer> map=new HashMap<>();
            int sum=0;
            int maxlen=Integer.MIN_VALUE;
            map.put(0,-1);
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == 0) sum += -1;
            else sum += 1;

            if(map.containsKey(sum)) {
                maxlen = Math.max(maxlen, i - map.get(sum));
            } else {
                map.put(sum, i);
            }
        }
        return maxlen;
    }
}