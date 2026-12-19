package ui;

import entity.Player;
import entity.Questions;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuestionView {

    Scanner scan = new Scanner(System.in);

    public QuestionView() {
    }

    public Questions showQuestion(Player player) throws IOException {
        // 负责人：sorry
        // player里有question_answer,在这里面抽题，抽完题后要把这个题给去掉
        // 然后把这个题打印出来
        // 注意打印的是题目
        // 提示输入答案，提示输入0退出该界面
        // 返回的是question，就是这个问题，供Question()判断这个是否正确

        // 游客登录不进行 txt 文件读写
        boolean isGuest = "游客登录".equals(player.getName());

        System.out.println("梗问答,答对有奖");
        System.out.println("输入答案对应选项，或输入0退出梗问答");

        List<Questions> remainingQuestions = player.getQuestion_answer();

        if (remainingQuestions == null || remainingQuestions.isEmpty()) {
            System.out.println("题库已经全答完了，你真牛逼");
            return null;
        }

        // remainingQuestions 是未被回答的问题
        // firstQuestion 是传入的问题
        Questions firstQuestion = remainingQuestions.remove(0);

        // 非游客才操作 txt：读取、删除第 9 行第一个题号、和写回
        if (!isGuest) {
            File file = new File("data", player.getName() + ".txt");
            List<String> lines = new ArrayList<>();

            // 1. 读取 txt
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(
                            new FileInputStream(file),
                            StandardCharsets.UTF_8
                    )
            )) {
                String line;
                while ((line = br.readLine()) != null) {
                    lines.add(line);
                }
            }

            // 2. 删除第 9 行，也就是索引 8 的第一个题号
            int targetIndex = 8;

            if (targetIndex < lines.size()) {
                String line = lines.get(targetIndex);
                int semicolonIndex = line.indexOf(';');

                if (semicolonIndex != -1) {
                    String newLine = line.substring(semicolonIndex + 1);
                    lines.set(targetIndex, newLine);
                }
            }

            // 3. 写回 txt
            try (BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(
                            new FileOutputStream(file),
                            StandardCharsets.UTF_8
                    )
            )) {
                for (String line : lines) {
                    bw.write(line);
                    bw.newLine();
                }
            }
        }

        System.out.println(firstQuestion.getQuestion());
        System.out.println(firstQuestion.getAns_A());
        System.out.println(firstQuestion.getAns_B());
        System.out.println(firstQuestion.getAns_C());
        System.out.println(firstQuestion.getAns_D());

        System.out.print("请输入答案:");

        return firstQuestion;
    }
}
