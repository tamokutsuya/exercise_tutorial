public class cakeShop {
    public static void main(String[] args) {

        int totalPrice = 0;

String[] cakeName = {"ショートケーキ", "モンブラン", "チョコレートケーキ", "いちごのタルト", "チーズケーキ"};
int[] cakePrice = {320, 350, 370, 400, 300};

        for(int i = 0; i < args.length; i += 2) {
            String cakes = args[i];
            int quantity = Integer.parseInt(args[i + 1]);
            int price = 0;

            for(int j = 0; j < cakeName.length; j++) {
                if(cakeName[j].equals(cakes)) {
                    price = cakePrice[j];
                    break;
                }
            }

            totalPrice += price * quantity;
        }

        int discount = 0;
        if(totalPrice >= 1000) {
            discount = (int)(totalPrice * 0.2);
            totalPrice = (int)(totalPrice * 0.8); // 20%割引
        };
        
        totalPrice = (int)(totalPrice * 1.08); // 消費税8%を加算
        System.out.println("合計金額が1000円以上なので20%割引になります！" + "" + discount + "円割引されました！");
        System.out.println("合計金額は" + totalPrice + "円です。");
    }
}
