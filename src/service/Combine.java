package service;

import entity.Player;

import java.util.Map;

public class Combine {

    public Combine() {
    }

    public void combine(Player player, int choose){
        //合成逻辑
        /*
         负责人　东升
         功能　
            根据传入的choose把对应的卡合成
            合成后调用抽卡函数，抽一张新的卡加入背包
            被合成的卡要减去三张
         参数　Player
         返回值　抽出的卡
         */
        ////玩家获得各个卡牌的数量和id对象
        Map<Integer, Integer> ownedCards = player.getOwnedCards();
        //抽卡对象
        Draw d=new Draw();
        //卡牌不存在或者卡牌数量小于3或者稀有度为SSR，打印提示，直接结束
        if(ownedCards.get(choose)==null||ownedCards.get(choose)<3||choose<=0||choose>96){
            System.out.println("输入错误");
            return;
        }
        //稀有度对象
        int a=0;
        //根据id判断合成卡牌的稀有度
        if(choose<=85){
            a=2;
        }else {
            a=3;
        }
        if(a!=0){
            //被合成的卡的数量减三
            Integer i = ownedCards.get(choose);
            ownedCards.put(choose,i-3);
            //合成一张更高稀有度的卡
            d.draw_1(player,a);
        }
    }
}
