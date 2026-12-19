package service;
import entity.Player;
import entity.Questions;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class Register {
    public Register() {
    }
    /*
        负责人　莲花落
        功能 player= new player(name,password) 传入name和password创建player 其他为默认值
            新建一个file对应这个player
           里面存player的内容
           成功返回true,失败返回false
        参数　name password
        返回值　boolean
        */
    public boolean register(String name,String password) throws IOException {
        //实现
        // 基础校验：用户名/密码不能为空，且不能重名
        if (name == null || password == null || name.equals("") || password.equals("")) {
            return false;
        }
        // 1. 新建一个 file 对应这个 player
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }

        File file = new File(dataDir, name + ".txt");

        // 文件已存在，视为用户名已注册，注册失败
        if (file.exists()) {
            return false;
        }

        // 2. 创建 player，其他数据走你构造方法里的默认值
        Player newPlayer = new Player(name, password);

        // 3 & 4. 创建文件并把 player 内容写入文件
        try {
            if (!file.createNewFile()) {
                return false;
            }
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                bw.write(newPlayer.getName());
                bw.newLine();
                bw.write(newPlayer.getPassword());
                bw.newLine();
                bw.write(newPlayer.getMoney()+"");
                bw.newLine();
                bw.write(newPlayer.getCount()+"");
                bw.newLine();
                bw.write(newPlayer.getSsrCount()+"");
                bw.newLine();
                bw.write(newPlayer.getSrCount()+"");
                bw.newLine();
                bw.write(newPlayer.getrCount()+"");
                bw.newLine();
                for(Map.Entry<Integer,Integer> entry:newPlayer.getOwnedCards().entrySet()){
                    bw.write(entry.getKey()+","+entry.getValue()+";");
                }
                bw.newLine();

                for(Questions q:newPlayer.getQuestion_answer()){
                    bw.write(q.getId()+";");
                }
            }

            // 5. 成功返回 true
            return true;
        } catch (IOException e) {
            System.out.println("注册失败");
            e.printStackTrace();
            // 如果文件已生成但写失败，删掉残文件，避免影响下次注册
            if (file.exists()) {
                file.delete();
            }
            return false;
        }
    }
}
