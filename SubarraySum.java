
public class SubarraySum {
    public static void main(String[] args) {
        int[] arr={2,3,4,-1,3};
        int result =subarraySum(arr);
        System.out.println((result));
    }
    static int subarraySum(int[] arr){
        //kadanes algo 
        //subarray sum = k;
        int sum = Integer.MIN_VALUE;
        int maxsum=0;
        for(int right=0;right<arr.length;right++){
            sum+=arr[right];
            maxsum = Math.max(sum, maxsum);

            if (sum < 0) {
                sum=0;
            }
        }
        return maxsum;
        
    }
}
