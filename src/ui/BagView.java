package ui;

import entity.Card;
import entity.CardPool;
import entity.Player;

import java.util.Map;
import java.util.Scanner;

public class BagView {

    public BagView() {
    }

    public void showbag(Player player, CardPool cardPool) {
//        巧糕
        //遍历player的ownedCards
        System.out.println("我的背包\n\n");
        //[梗名称] [稀有度] [数量]
        Scanner scan=new Scanner(System.in);//sorry新增
        Map<Integer, Integer> bag = player.getOwnedCards();
        if (bag.isEmpty()) {
            System.out.println("背包为空，按回车返回菜单");//sorry新增
            scan.nextLine();//sorry新增
            return;
        }
        for (Map.Entry<Integer, Integer> entry : bag.entrySet()) {
            int cardId = entry.getKey();
            int count = entry.getValue();
            Card card = cardPool.getCardById(cardId);
            if (card == null) {
                System.out.println("未知卡牌 " + cardId + " x" + count);
                continue;
            }
            System.out.println(card.getRarityName() + "  " +card.getName()  + "  x" + count);
        }
        System.out.print("按回车返回菜单");//sorry新增
        scan.nextLine();//sorry新增
    }
}
