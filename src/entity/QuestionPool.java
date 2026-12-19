package entity;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class QuestionPool {
    List<Questions> questionPool = new ArrayList<>();
    private static Path path=Path.of("resource/questions/meme_questions_100.txt");

    public  QuestionPool() {
        //questionPool.add()
        try(Stream<String> lines= Files.lines(path, StandardCharsets.UTF_8)){
            lines.forEach(
                    line->{
                        String[]qus=line.split(",");
                        Questions questionFromtxt=new Questions(Integer.parseInt(qus[0]),qus[1],qus[2],qus[3],qus[4],qus[5],qus[6].charAt(0));
                        questionPool.add(questionFromtxt);
                    }

            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public  List<Questions> getQuestionPool() {
        return questionPool;
    }
}
