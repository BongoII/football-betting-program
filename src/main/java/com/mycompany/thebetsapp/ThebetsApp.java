/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.thebetsapp;
import java.util.Scanner;
/**
 *
 * @author makge
 */
public class ThebetsApp {
 Scanner scanner=new Scanner(System.in);
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
  String EnteredHometeam;String EnteredAwayteam;
 System.out.println("Enter the home teams name");
 EnteredHometeam=scanner.nextLine();
 System.out.println("Enter the away team name");
 EnteredAwayteam=scanner.nextLine();
 int Form=0;int ConcededDifference=0;int ScoreDifference=0;
     form(Form);
     XG(ScoreDifference,ConcededDifference);
     System.out.println("here are the teams");
    }
    //heare is where your gonna store and genarate the file that will be store for future analysis on improving the system
           public void FileGeneration(){
        


    }
           //method to see the percentage of the home teams head-to-head wins average form
           //Add the away team for to comoare against home team to see which is better
    public static void form(int Form){
 Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the total number of previus games played by this team");
        int PreviousNumOfteams=scanner.nextInt();
    System.out.println("Enter the amount wins of wins in the previous games");
    int totalWins=scanner.nextInt();
        int AveWinPercentage=totalWins/PreviousNumOfteams*100;
        System.out.println("Enter the amount of home games");
        int HomeGamesPlayed=scanner.nextInt();
        System.out.println("Home much have the won");
        int HomeGamesWon=scanner.nextInt();
        int AveHomeWin=HomeGamesWon/HomeGamesPlayed;
        Form=(AveWinPercentage+AveHomeWin)/2;
        if(Form>50){
            System.out.println("Team form meets requirments");
        }
        else{
            System.out.println("Team form does mot meet requirements");
        }

    }
    // method to calculate the relation between xg and the actual goals score/conceded
public static void XG(int ScoreDifference,int ConcededDifference){
     Scanner scanner=new Scanner(System.in);
    System.out.println("Your going to check the amount of goals scored in the previous games are equal/closer to the xG");
    System.out.println("Enter how many games are going to enter");
    System.out.println("The games will be enter in order per game");
    int NumberOfGames=scanner.nextInt();
    int TotalxGFor=0;int TotalxGAgaints=0;
    int TotalGoalsScore=0;int TotalGoalsConceded=0;int MenuChoice=0;
    //while loop for the menu to run until user is finished using the applicaiton
    while(MenuChoice!=5){
    //Cretion of a menu to enter the value for the int above
          System.out.println("Your gonna enter the following the items for the calculation:"
                  + "\n1.Total xG-for"
                  + "\n2.Total xG-Against"
                  + "\n3.Total Goals Score"
                  + "\n4.Total Goals Conceded"
                  + "\n5.Exit");
           MenuChoice=scanner.nextInt();
           if(MenuChoice==1){
          //for loop of entering a xg for
    for(int v=0;v<=NumberOfGames;v++){
 System.out.println("Enter Xgfor in game"+v);
 TotalxGFor+=scanner.nextInt();
    }
           }
    if(MenuChoice==2){
    //for loop for entering xg against
       for(int v=0;v<=NumberOfGames;v++){
 System.out.println("Enter Xg against");
 TotalxGAgaints+=scanner.nextInt();
    }
    }
       if(MenuChoice==3){
       //for loop for entering goals scored
              for(int v=0;v<=NumberOfGames;v++){
 System.out.println("Xgfor");
 TotalGoalsScore+=scanner.nextInt();
    }
    }
       if(MenuChoice==4){
              // for loop for entering goals conceded
           for(int v=0;v<=NumberOfGames;v++){
 System.out.println("Enter goals conceded for game"+v);
 TotalGoalsConceded+=scanner.nextInt();
    }
           }
    }
       ScoreDifference=TotalxGFor-TotalGoalsScore;
       ConcededDifference=TotalxGAgaints-TotalGoalsConceded;
    }
    
    
 
}

