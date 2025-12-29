public class Maxstock {

    public static int buyandsellStocks(int prices[]){
        int buyprice =Integer.MAX_VALUE;
        int Maxprofit=0;

        for(int i=0;i<prices.length;i++){
            if(buyprice<prices[i]){
                int profit=prices[i]-buyprice;//todays profit
                Maxprofit=Math.max(Maxprofit,profit);// golbal full profit
            }else{
                buyprice=prices[i];
            }
        }
        return Maxprofit;
    }
    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};
        
        System.out.println(buyandsellStocks(prices));
    }
    
}
