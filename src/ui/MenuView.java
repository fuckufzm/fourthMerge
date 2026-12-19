package ui;

import entity.Player;

public class MenuView {
    public MenuView() {
    }

    public void showMenu(Player player){
//        巧糕

        System.out.println("【梗神榜 · 主菜单】");
        System.out.println("当前身份:" + player.getName() +  "  剩余抽数:" + player.getMoney());
        System.out.println("1 单抽      2 十连抽    3 显示背包    4 欧气分析");
        System.out.println("5 梗问答    6 合成      7 团队介绍    8 退出登录");
        System.out.print("请选择功能编号： ");
    }

}
