import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1. Item（アイテム）だけを格納できる専用のリストを作成
        ArrayList<Item> marketItems = new ArrayList<>();

        // 2. リストに新しいアイテムをどんどん追加していく
        marketItems.add(new Item("AK-47 | レッドライン", 3500));
        marketItems.add(new Item("バタフライナイフ | マーブルフェード", 45000));
        marketItems.add(new Item("ネームタグ", 250));

        System.out.println("【マーケット出品一覧】");

        // 3. 拡張for文：リストの中身がなくなるまで、1つずつ順番に取り出して処理する
        for (Item item : marketItems) {
            item.showInfo();
        }
    }
}