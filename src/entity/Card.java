package entity;
//卡的类

public class Card {
    private int id;//卡的唯一编号
    private String name;//卡牌名字
    private int rarity;//稀有度,1:R,2:SR,3:SSR，4：UR
    private String description;//介绍文案
    private String audioPath;//音频路径

    public Card(int id,String name, int rarity, String description, String audioPath) {
        this.id=id;
        this.name = name;
        this.rarity = rarity;
        this.description = description;
        this.audioPath = audioPath;
    }//构造方法

    public Card() {
    }//空构造方法


    //因为所有值都是private，所以每个值都有一个get,用来获取值
    public String getName() {
        return name;
    }

    public int getRarity() {
        return rarity;
    }

    public String getDescription() {
        return description;
    }

    public String getAudioPath() {
        return audioPath;
    }

    public int getId() {
        return id;
    }


    //巧糕改的架构
    public String getRarityName() {
        switch (rarity) {
            case 1: return "R";
            case 2: return "SR";
            case 3: return "SSR";
            case 4: return "UR";
            default: return "未知";
        }
    }
}
