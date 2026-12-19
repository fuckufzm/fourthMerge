package service;

import entity.Player;
import entity.QuestionPool;
import entity.Questions;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Login {
    public Login() {
    }

    public Player login(String name, String password) throws IOException {

        /*
         负责人　小清
         功能 登录逻辑
        根据传入的用户名判断是否登录成功
        从文件中读取数据，赋值给player
        文件存放在data文件夹中
        如果登录成功，那么返回从文件中读取的player
        如果登录失败,返回null
         参数　name password
         返回值　Player
         */

//        注册了这个账号就应该存在，所以只需要判断输入是否正确，密码是否正确

//        文件路径
        File file = new File("data",name + ".txt");
        if (!file.exists()) return null;
//        读取文件
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
//        读取各个数据
        int money, count, ssrCount, srCount, rCount;
        List<Questions> question_answer = new ArrayList<>();
        Map<Integer, Integer> ownedCards = new HashMap<>();
        br.readLine();//第一行
        String ps = br.readLine().trim();//第二行
        if (!(ps.equals(password))) return null;
        money = Integer.parseInt(br.readLine());//第三行
        count = Integer.parseInt(br.readLine());//第四行
        ssrCount = Integer.parseInt(br.readLine());//第五行
        srCount = Integer.parseInt(br.readLine());//第六行
        rCount = Integer.parseInt(br.readLine());//第七行
        String oc = br.readLine();//第八行
        if (oc != null && !oc.trim().isEmpty()) {
            for (String map : oc.split(";")) {
                String[] parts = map.split(",");
                ownedCards.put(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
            }
        }
        String qa = br.readLine();//第九行
      //  获取题库
        QuestionPool pool = new QuestionPool();
        List<Questions> questions = pool.getQuestionPool();
        if (qa != null && !qa.trim().isEmpty()) {
            for (String s : qa.split(";")) {
//                 获取题目编号
                int id = Integer.parseInt(s.trim());
                if (id < 1 || id > questions.size()) {
                    return null;
                }
//                根据编号获取对应的题目对象
                Questions q = questions.get(id-1);
//                添加进集合
                question_answer.add(q);
            }
        }
        br.close();
        return new Player(
                name,
                password,
                money,
                ownedCards,
                count,
                ssrCount,
                srCount,
                rCount,
                question_answer
        );
    }
}
