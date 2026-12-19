package entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Player {
    //每个账号对应一个player
    private String name;//用户名
    private String password;//密码

    private int money;//钱，就是抽数
    private Map<Integer,Integer> ownedCards;//这个账号拥有的卡,卡的id映射卡的数量
    private List<Questions> question_answer;

    private int Count;//抽卡总数
    private int ssrCount;//抽到ssr的数量
    private int srCount;//抽到sr的数量
    private int rCount;//抽到r的数量

    QuestionPool questionPool=new QuestionPool();
    //创建新的账号用的构造方法
    //需要输入用户名和密码
    //其他数据初始化,初始抽数20，Count都为0,拥有的卡创建List
    public Player(String name, String password) {
        this.name = name;
        this.password = password;
        this.money = 20;
        this.ownedCards = new HashMap<>();
        this.Count = 0;
        this.ssrCount = 0;
        this.srCount = 0;
        this.rCount = 0;
        this.question_answer= questionPool.getQuestionPool();
    }

    //读取存档用的构造
    //读取存储的各个数据
    public Player(String name, String password, int money, Map<Integer,Integer> ownedCards, int count, int ssrCount, int srCount, int rCount, List<Questions> question_answer) {
        this.name = name;
        this.password = password;
        this.money = money;
        this.ownedCards = ownedCards;
        this.Count = count;
        this.ssrCount = ssrCount;
        this.srCount = srCount;
        this.rCount = rCount;
        this.question_answer= question_answer;
    }

    //抽卡时调用，更新统计
    public void add(Card newCard){
        Count++;//总抽卡数量加1
        //判断稀有度，然后该稀有度卡加1
        int rarity=newCard.getRarity();
        if(rarity==1){
            rCount++;
        }else if(rarity==2){
            srCount++;
        }else if(rarity==3){
            ssrCount++;
        }
        //所拥有的卡牌数量加1
        int cid=newCard.getId();
        ownedCards.put(cid,ownedCards.getOrDefault(cid,0)+1);

    }

    //用户名和密码不能更改，所以这两个只有get
    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    //Money需要修改，所以有get和set
    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    //
    public Map<Integer, Integer> getOwnedCards() {
        return ownedCards;
    }

    public int getCount() {
        return Count;
    }

    public int getSsrCount() {
        return ssrCount;
    }

    public int getSrCount() {
        return srCount;
    }

    public int getrCount() {
        return rCount;
    }

    public List<Questions> getQuestion_answer() {
        return question_answer;
    }

    public void setQuestion_answer(List<Questions> question_answer) {
        this.question_answer = question_answer;
    }
}
