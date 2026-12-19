package ui;

import entity.Card;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class DrawView {

    public DrawView() {
    }

    public void showDraw(Card card) {
//        炮鸽
        //打印抽到的卡片：
        //梗名称
        //稀有度（R / SR / SSR）
        //梗文案
        //播放该梗对应音频：card类中audioPath存放的是音频路径
        System.out.println("抽卡界面测试");
        String card_name= card.getName();
        String card_rarity="";
        switch (card.getRarity()){
            case 1->{
                card_rarity=color("R ★★★","94");//蓝色
            }
            case 2->{
                card_rarity=color("SR ★★★★","95");//紫色
            }
            case 3->{
                card_rarity=color("SSR ★★★★★","91");//红色
            }
            case 4->{
                card_rarity=color("UR ★★★★★★","93");//黄色
            }
            default -> {
                card_rarity="???";
            }
        };
        String card_text=card.getDescription();

        System.out.println("╔"+"═".repeat(48));
        System.out.println("║"+color("!","1;91")+"你获得了："+card_name);
        System.out.println("║"+color("✦","1;93")+"文案："+card_text);
        System.out.println("║"+color("❖","1;94")+"稀有度："+card_rarity);
        System.out.println("╚"+"═".repeat(48));

        playmusic(card.getAudioPath());//播放音乐
    }

    private void playmusic(String audioPath) {
        if(audioPath==null){
            System.out.println("音频路径不存在");
            return;
        }
        File audioFile=new File(audioPath);
        if(!audioFile.exists()){
            System.out.println("音频文件不存在");
            return;
        }

        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            System.out.println("播放音频失败：" + e.getMessage());
        }
    }
    private static String color(String text,String code){//设定字体颜色
        return "\u001B["+code+"m"+text+"\u001B[0m";
    }
}
