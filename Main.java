import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        // 1. リストの操作 (ArrayList)
        ArrayList<String> tools = new ArrayList<>();
        tools.add("Docker");
        tools.add("Google Cloud");
        tools.add("Suricata");
        
        System.out.println("【リスト操作】");
        System.out.println("登録されたツール: " + tools);
        System.out.println("1番目のツール: " + tools.get(0));

        System.out.println("\n-------------------\n");

        // 2. 日付の操作 (LocalDateTime)
        LocalDateTime now = LocalDateTime.now();
        
        System.out.println("【日付操作】");
        System.out.println("そのままの時刻: " + now);

        // 人間が見やすい形式にフォーマット（変換）する
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH時mm分");
        String formattedDate = now.format(formatter);
        System.out.println("フォーマット後: " + formattedDate);
    }
}