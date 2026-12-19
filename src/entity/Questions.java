package entity;

public class Questions {
    private String question;
    private String ans_A;
    private String ans_B;
    private String ans_C;
    private String ans_D;
    private char ans;
    private int id;

    public Questions(int id,String question, String ans_A, String ans_B, String ans_C, String ans_D, char ans) {
        this.id=id;
        this.question = question;
        this.ans_A = ans_A;
        this.ans_B = ans_B;
        this.ans_C = ans_C;
        this.ans_D = ans_D;
        this.ans = ans;
    }

    public String getQuestion() {
        return question;
    }

    public String getAns_A() {
        return ans_A;
    }

    public String getAns_B() {
        return ans_B;
    }

    public String getAns_C() {
        return ans_C;
    }

    public String getAns_D() {
        return ans_D;
    }

    public char getAns() {
        return ans;
    }

    public int getId() {
        return id;
    }
}
