public class BuySell{
    public static void main(String[] args) {
        int[] prices={20,45,3,40};
        System.out.println(buySellStock(prices));

    }
    static int buySellStock(int[] prices){
        int maxprofit=Integer.MIN_VALUE;
        int minprice = Integer.MAX_VALUE;
        for(int price : prices ){
            if(price < minprice){
                minprice=price;
            }
            else{
                int profit =price- minprice;
                maxprofit=Math.max(maxprofit,profit);
            }

        }
        return maxprofit;   
    }
}
