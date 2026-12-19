package service;

import entity.Card;
import entity.CardPool;
import entity.Player;
import java.util.ArrayList;
import java.util.List;


import java.util.Random;

public class Draw {
    public Draw() {
    }
    /*
         负责人　炮鸽
         功能　调用 Draw.draw 抽卡，展示结果
               抽卡失败时提示玩家
               注意只抽一次
               先随机稀有度，再在对应卡池找卡片
               调用player.add()方法更新统计
         参数　player
         返回值　抽出的卡
         */
    public Card draw(Player player){
        //抽卡逻辑
        int draw_rarity=getRarity();
        Card newCard=getCard(draw_rarity);
        if(newCard!=null){//如果抽卡失败返回null
            player.add(newCard);
            player.setMoney(player.getMoney()-1);
            return newCard;
        }else{
            return null;
        }
    }

    //这个是传入稀有度抽卡，在对应的稀有度卡池里抽取
    //用于合成抽卡
    public Card draw_1(Player player,int rarity){
        Card newCard=getCard(rarity);
        if(newCard!=null){
            player.add(newCard);
            player.setMoney(player.getMoney()-1);//减去一个抽数
            return newCard;
        }else{
            return null;
        }
    }

    private static Random r=new Random();

    //根据稀有度从对应卡池中抽取卡牌
    private static Card getCard(int rarity) {
        CardPool cardPool = new CardPool();
        List<Card> draw_pool=new ArrayList<>();
        switch (rarity){
            case 1->{//r
                draw_pool = cardPool.getPool_r();
            }
            case 2->{//sr
                draw_pool = cardPool.getPool_sr();
            }
            case 3->{//ssr
                draw_pool = cardPool.getPool_ssr();
            }
            case 4->{//ur
                draw_pool = cardPool.getPool_ur();
            }
        }
        int pool_len= draw_pool.size();//获取卡池长度
        if(pool_len!=0){//卡池为空则失败
            int draw_index= r.nextInt(draw_pool.size());
            return draw_pool.get(draw_index);
        }else{
            System.out.println("抽卡失败");
            return null;
        }
    }

    private static int getRarity(){//随机稀有度
        int index=r.nextInt(100)+1;
        if(index>=1&&index<=85){//R:85%
            return 1;
        }else if(index>85&&index<=96){//SR:11%
            return 2;
        }else if(index>96&&index<=99){//SSR:3%
            return 3;
        }else{//UR:5%
            return 4;
        }
    }

}
