package entity;

import service.Read_card;

import java.util.ArrayList;
import java.util.List;


public class CardPool {
    List<Card> pool_ssr = new ArrayList<>();//ssr卡池
    List<Card> pool_sr = new ArrayList<>();//sr卡池
    List<Card> pool_r = new ArrayList<>();//r卡池
    List<Card> pool_ur = new ArrayList<>();//ur卡池

    Read_card read_card=new Read_card();


            /*
        负责人　莲花落
        功能 :按照id来创建卡，id同时也是pool的索引
            int id,String name, int rarity, String description, String audioPath
        参数　
        返回值　boolean
        */

    public CardPool() {
        pool_ssr=read_card.read_card(3);
        pool_sr=read_card.read_card(2);
        pool_r=read_card.read_card(1);
        pool_ur=read_card.read_card(4);



    }

    public List<Card> getPool_ssr() {
        return pool_ssr;
    }

    public List<Card> getPool_sr() {
        return pool_sr;
    }

    public List<Card> getPool_r() {
        return pool_r;
    }

    public List<Card> getPool_ur() {
        return pool_ur;
    }
    //巧糕改的架构
    public Card getCardById(int id) {
        for (Card c : pool_ssr) if (c.getId() == id) return c;

        for (Card c : pool_sr)  if (c.getId() == id) return c;

        for (Card c : pool_r)   if (c.getId() == id) return c;

        for (Card c : pool_ur)  if (c.getId() == id) return c;
        return null;
    }
}
