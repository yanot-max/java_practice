public class Item {
    // 【変更】privateをつけて、外部から直接データをいじれないようにする（カプセルで包む）
    private String name;
    private int price;

    public Item(String name, int price) {
        this.name = name;
        setPrice(price); // 初期設定時も必ず下記のチェック処理を通す
    }

    // 【追加】価格を変更するための専用の窓口（セッターと呼びます）
    public void setPrice(int newPrice) {
        if (newPrice < 0) {
            System.out.println("【エラー】 " + this.name + " の価格をマイナスには設定できません！");
        } else {
            this.price = newPrice;
        }
    }

    public void showInfo() {
        System.out.println("アイテム名: " + this.name + " | 取引価格: " + this.price + "円");
    }
}