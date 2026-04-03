import java.util.HashMap;

public class LongestSubstring {
    public static void main(String[] args){
        String name = "leetcode";
        int result = longestSubstringWithoutReatingCharacters(name);;
        System.out.println((result));
    }
    static int longestSubstringWithoutReatingCharacters(String string){
        //leetcode
        //sliding window - expand and shrinksame aya toh shrink
        HashMap<Character,Integer> map = new HashMap<>();
        int left=0;
        int maxlength=0;
        for(int right=0 ; right < string.length() ; right++){
            char ch= string.charAt(right);
            if(map.containsKey(ch)){
                left = Math.max(left,map.get(ch)+1);
            }
            map.put(ch, right);
            maxlength=Math.max(maxlength,right-left+1);
        }
        return maxlength;
    }
}
