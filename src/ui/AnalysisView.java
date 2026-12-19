package ui;

import entity.Player;

import java.util.Scanner;

public class AnalysisView {
    public AnalysisView() {
    }

    public void showAnalysis(Player player) {
//        巧糕
//        注意根据传入的player里面的数据来打印不同的数据
        //展示抽卡统计数据：
        //当前已经进行：n 抽
        int n = player.getCount();
        //抽出 SSR：a 张
        int a = player.getSsrCount();
        //抽出 SR：b 张
        int b = player.getSrCount();
        //抽出 R：c 张
        int c = player.getrCount();
        //出金概率：m%
        double rate = 0;
        if (n > 0) {
            rate = (double) a / n * 100;
        }
        //评价：非酋 / 欧皇
        String judge;
        if (rate >= 3) {
            judge = "欧皇";
        } else {
            judge = "非酋";
        }
        System.out.println("当前已经进行:" + n + "抽");
        System.out.println("抽出SSR:" + a + "张");
        System.out.println("抽出SR:" + b + "张");
        System.out.println("抽出R:" + c + "张");
        System.out.printf("出金概率:%.2f%%\n", rate);
        System.out.println("评价为:" + judge);
        System.out.println("按回车返回菜单>");
        Scanner scan=new Scanner(System.in);//新增
        scan.nextLine();//新增  用来达到按回车才能返回菜单的目的
    }
}
