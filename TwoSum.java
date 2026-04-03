//code to find two sum where two numbers equals target
import java.util.Arrays;
public class TwoSum{
    public static void main(String[] args) {
        int[] arr = {1,2,4,5};
        int target = 5;
        int[] result = twoSum(arr, target);
        System.out.println(Arrays.toString(result));

    }

    static int[] twoSum(int[] arr , int target){
        //sorted array - two pointer
        //unsorted array - hashmap
        //{1,4,6,8}
        //target=5
        int left=0;
        int right = arr.length-1;
        while(left<right){
            int sum = 0;
            sum = arr[left] +  arr[right];
            if(sum==target){
                return new int[]{left,right};
            }
            else{
                if (sum<target) {
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        return new int [] {-1,-1};
        
    }

}