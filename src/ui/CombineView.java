package ui;

import entity.Card;
import entity.CardPool;
import entity.Player;

import java.util.Map;
import java.util.Set;

public class CombineView {
    public CombineView() {
    }
    public void showCombine(Player player){
    //        负责人：东升
    //展示可合成的卡片列表与合成选项：
    //1. [梗名称1] [稀有度] [数量]
    //2. [梗名称2] [稀有度] [数量]
    //3. [梗名称3] [稀有度] [数量]
//        提示用户输入对应的编号来进行合成
//        提示输入0退出
        System.out.println();
        //玩家获得各个卡牌的数量和id对象
        Map<Integer, Integer> ownedCards = player.getOwnedCards();
        //各个卡牌的数量和id的集合对象
        Set<Map.Entry<Integer, Integer>> entries = ownedCards.entrySet();
        //卡池对象
        CardPool cardPool=new CardPool();
        //标记变量，用于判断有无可以合成的卡牌
        boolean f=true;
        //卡的对象
        Card c=new Card();
        System.out.println("SSR卡牌无法合成，可以合成的卡牌如下：");
        //遍历各个卡牌的数量和id的集合对象
        for(Map.Entry<Integer,Integer>entry:entries){
            //判断卡的数量是否大于等于3
            if(entry.getValue()>=3){
                //id<=85到稀有度为R的集合中找卡牌
                if(entry.getKey()<=85){
                    c=cardPool.getPool_r().get(entry.getKey()-1);
                    //id<=96到稀有度为SR的集合中找卡牌
                }else if(entry.getKey()<=96){
                    c=cardPool.getPool_sr().get(entry.getKey()-86);
                }
                //判断稀有度是否为R或者SR
                if(c.getRarity()==1||c.getRarity()==2){
                    //确定稀有度
                    String r="0";
                    if(c.getRarity()==1){
                        r="R";
                    }else{
                        r="SR";
                    }
                    //打印卡牌
                    System.out.println("id："+c.getId()+" 梗名称："+c.getName()+
                            " 稀有度："+r+" 数量："+entry.getValue());
                    f=false;
                }
            }
        }
        //没有可以合成的卡牌，打印提示
        if(f){
            System.out.println("无可合成的卡牌");
        }
        //打印输入提示
        System.out.println("输入想要合成卡牌的id,输入0返回菜单界面");
    }
}
