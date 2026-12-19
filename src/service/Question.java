package service;

import entity.Player;
import entity.Questions;

public class Question {

    public Question() {

    }

    public static void question(Player player, Questions question, char choose) {
        //问答逻辑
        /*
         负责人　sorry
         功能　
            根据传入的题目和choose判断是否正确
            如果正确：
            获得奖励：在player中修改数据，提示回答正确
            如果错误：
            提示回答错误
         参数　Player question choose
         返回值
         */
        if (question.getAns() == choose) {
            player.setMoney(player.getMoney()+1);
            System.out.println("恭喜你回答正确，money(剩余次数)+1");
        }else{
            System.out.println("回答错误");
        }
    }
}