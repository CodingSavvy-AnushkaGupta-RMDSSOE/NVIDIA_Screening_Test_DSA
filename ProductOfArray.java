import java.util.Arrays;

public class ProductOfArray{
    public static void main(String[] args){
        int[] nums={2,3,4,5};
        System.out.println(Arrays.toString(productExceptSelf(nums)));
    }
    static int[] productExceptSelf(int[] nums){
    int n = nums.length;
    int[] res = new int[n];

    // Left
    res[0] = 1;
    for(int i = 1; i < n; i++) {
        res[i] = res[i-1] * nums[i-1];
    }

    // Right
    int right = 1;
    for(int i = n-1; i >= 0; i--) {
        res[i] = res[i] * right;
        right = right * nums[i];
    }

    return res;
}
    }