package service;

import entity.CardPool;
import entity.Player;
import entity.QuestionPool;
import entity.Questions;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class SaveFile {
    public SaveFile() {
    }
    /*
        负责人　创哥
        功能 :按照格式把play的值保存在data文件夹中
        参数　Player
        返回值　
        */
    public void save(Player player){

        CardPool c = new CardPool();

        String parent ="data//";
        File file = new File(parent+player.getName()+".txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))){

            bw.write(player.getName()+" ");
            bw.newLine();

            bw.write(player.getPassword());
            bw.newLine();

            bw.write(player.getMoney() + "");
            bw.newLine();

            bw.write(player.getCount() + "");
            bw.newLine();

            bw.write(player.getSsrCount() + "");
            bw.newLine();

            bw.write(player.getSrCount() + "");
            bw.newLine();

            bw.write(player.getrCount() + "");
            bw.newLine();

            for(Map.Entry<Integer,Integer> entry:player.getOwnedCards().entrySet()){
                bw.write(entry.getKey()+","+entry.getValue()+";");
            }
            bw.newLine();

            for(Questions q:player.getQuestion_answer()){
                bw.write(q.getId()+";");
            }

        }catch (Exception e){
            System.out.println("保存失败");
        }

    }


//    public static void main(String[] args) {
//        Map<Integer,Integer> m =new HashMap<>();
//        QuestionPool questionPool=new QuestionPool();
//        for(int i=0;i<20;i++){
//            m.put(i,i*2);
//
//        }
//        Player p =new Player("chuangge","123",20,m,20,15,3,2,questionPool.getQuestionPool());
//        save(p);
//    }


}
