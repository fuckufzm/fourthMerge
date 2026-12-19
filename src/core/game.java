package core;

import entity.Card;
import entity.CardPool;
import entity.Player;
import entity.Questions;
import service.*;
import ui.*;

import java.io.IOException;
import java.util.Scanner;

public class game {
    //初始化所有ui
    AnalysisView analysisView = new AnalysisView();
    BagView bagView=new BagView();
    CombineView combineView=new CombineView();
    DrawView drawView=new DrawView();
    LoginView loginView=new LoginView();
    MenuView menuView=new MenuView();
    QuestionView  questionView = new QuestionView();
    TeamView teamView=new TeamView();

    //初始化所有业务
    CardPool cardPool=new CardPool();
    Combine combine=new Combine();
    Draw draw= new Draw();
    Login login=new Login();
    Question question=new Question();
    Register register=new Register();
    SaveFile saveFile= new SaveFile();

    Scanner scan = new Scanner(System.in);//输入
    Player player;//进修操作的player对象，他的值就是登录账号的值



    //1. 登录账号
    //2. 注册账号
    //3. 游客登录
    //4. 退出游戏
    public void gameStart() throws IOException {
        while(true){

            loginView.showLogin();
            int choose=scan.nextInt();
            switch (choose){
                case 1: {
                    System.out.print("请输入用户名:");
                    String name_login = scan.next();
                    System.out.print("请输入密码:");
                    String password_login = scan.next();//输入账号密码传入login中
                    try {
                        player = login.login(name_login, password_login);//登录逻辑
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    if (player != null) {
                        System.out.println("登录成功");
                        start();
                    } else {
                        System.out.println("登录失败");
                    }
                    break;
                }
                case 2: {
                    System.out.println("开始注册账号");
                    System.out.print("输入注册的用户名:");
                    String name_register = scan.next();
                    System.out.print("输入注册的密码:");
                    String password_register = scan.next();
                    try {
                        if (register.register(name_register, password_register)) {
                            System.out.println("注册成功");

                        } else {
                            System.out.println("注册失败");
                        }
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                }

                case 3: {
                    player = new Player("游客登录", "");

                    System.out.println("游客登录成功");
                    start();
                    break;
                }
                case 4:{
                    System.out.println("感谢游玩");
                    System.exit(0);
                }
                default:{
                    System.out.println("输入错误，请重新输入");
                    break;
                }
            }


        }




    }

    private void start() throws IOException {
        int status=0;
        while(true){
            menuView.showMenu(player);
            int choose=scan.nextInt();
            switch (choose){
                case 1:{
                    //单抽
                    //首先调用抽卡函数抽出一张卡，放在new_card中
                    //然后showDraw打印抽到的这张卡
                    if(player.getMoney()>0) {
                        Card new_card = draw.draw(player);
                        drawView.showDraw(new_card);
                    }else{
                        System.out.println("当前抽数不足，无法进行抽卡");
                    }
                    break;
                }
                case 2:{
                    //十连：相当于10个单抽
                    if(player.getMoney()>=10){
                        for(int i=0;i<10;i++) {
                            Card new_card=draw.draw(player);
                            drawView.showDraw(new_card);
                        }
                    }else{
                        System.out.println("当前抽数不足，无法进行抽卡");
                    }

                    break;
                }
                case 3:{
                    //传入player,根据player的数据打印背包界面（就是他拥有的卡ownedCard）
                    bagView.showbag(player,cardPool);
                    break;
                }
                case 4:{
                    //打印欧气分析界面
                    //根据传入的player来打印分析数据
                    analysisView.showAnalysis(player);
                    break;
                }
                case 5:{
                    //首先q先接收showQuestion返回的问题，并且打印对应的问题
                    //然后用户输入选择
                    //最后把player 和 问题 和 选择 传入Question.question()方法中判断是否正确，并执行奖励
                    //输入0退出该界面
                    while(true) {
                        Questions q = questionView.showQuestion(player);
                        char c = scan.next().charAt(0);
                        if(c=='0') break;//需要和151行互换
                        question.question(player, q, c);

                    }
                    break;
                }
                case 6:{
                    while(true) {
                        //首先showCombine先展示可以合成的卡
                        //然后用户输入需要合成的卡
                        //最后把player 和 用户输入传入combine.Combine中执行合成逻辑
                        //输入0退出该界面
                        combineView.showCombine(player);
                        int c = scan.nextInt();
                        if(c==0) break;
                        combine.combine(player, c);

                    }
                    break;
                }
                case 7:{
                    //打印Team的信息
                    teamView.showTeam();
                    scan.nextLine();
                    break;
                }
                case 8:{
                    //保存
                    //按照固定格式保存在文件中
                    if(!player.getName().equals("游客登录")){
                        saveFile.save(player);
                    }
                    status=1;
                    break;
                }
                default:{
                    System.out.println("输入错误");
                }

            }

            if(status==1) break;

        }
    }


}
