package service;

import entity.Card;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Read_card {
    public Read_card() {
    }

    /*
        负责人　莲花落
        功能 :卡的信息文件存放在resource文件夹中
                按照id,名称,稀有度,文案读取
                每张卡都要新建一个Card id0 (id1 id2 id3...idn)看情况是从0开始还是从1开始
                把对应的数据保存在对应对象的属性中
                返回List,对应所有这个稀有度的卡，注意把ssr sr r ur 分开存

                音频存放在resource/audio文件夹中
                要把文件路径保存在Card.audio中
                注意文件编号要和Card的id一致
                注意:是给Card的audio属性赋值，方便读取

                这个方法使用在Cardpool中
        参数　int rarity
        返回值　List<Card>
        */
    public List<Card> read_card(int rarity){
        List<Card> list = new ArrayList<>();
        String cardPath = "resource/card/card.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(cardPath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue; // 跳过空行
                }

                // 按逗号拆分：id,名称,稀有度,文案（limit=4 保证文案里的逗号不被切断）
                String[] parts = line.split(",", 4);
                if (parts.length < 4) {
                    continue; // 格式不对的行跳过
                }

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    int cardRarity = Integer.parseInt(parts[2].trim());
                    String desc = parts[3].trim();

                    // 只收集指定稀有度的卡
                    if (cardRarity == rarity) {
                        // 音频路径与 id 保持一致，比如 resource/audio/1.wav
                        String audioPath = "resource/audio/" + id + ".wav";

                        Card card = new Card(id, name, cardRarity, desc, audioPath);
                        list.add(card);// 添加到列表
                    }
                } catch (NumberFormatException e) {
                    // 单条数据格式错误，跳过该行，不影响其余卡牌读取
                    System.out.println("跳过格式错误的卡牌数据：" + line);
                }
            }
        } catch (IOException e) {
            System.out.println("读取卡牌文件失败：" + cardPath);
            e.printStackTrace();
        }
        return list;

    }
}
