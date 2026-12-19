
package ui;

import java.util.Scanner;

public class TeamView {
    public TeamView() {
    }
    public void showTeam(){
//        巧糕
//        团队介绍
        System.out.println("团队介绍\n\n\n"+
                "心动Java部\n"+
                "团队共7人\n"+
                "1.小清\n"+
                "2.创哥\n"+
                "3.东升\n"+
                "4.莲花落\n"+
                "5.sorry\n"+
                "6.炮鸽\n"+
                "7.巧糕\n"+
                "按回车返回菜单>");
        Scanner scan=new Scanner(System.in);
        scan.nextLine();
    }
}