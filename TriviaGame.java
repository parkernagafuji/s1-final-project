import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.awt.*; 


public TriviaGame(){
    
    JFrame myFrame = new JFrame();
    myFrame.setTitle("Parker and Abi's Trivia Game - Theme AHS!");
    myFrame.setSize(300, 300);
    myFrame.add(this);
    myFrame.setVisible(true);

    addMouseListener(this);
    Questions();
    start();

    public void paintComponent(Graphics g){
        super.repaint();
        g.drawString("Parker and Abi's Trivia Game", 100, 50);
        g.drawString("Current Level:" + current level, 100, 90);
        g.drawString("Score" + score, 100, 120);
        g.drawString("Click to continue", 80, 150);

    }

    private void start(){
        // welcome to trivia and starting on easy
    }

    private Question getQuestion(){
        for(Question q : list){
            //if q.getLevel().equals(level())
            return q;
        }
        return null;
    }
    private String levelUp(String current){
        if(current.equals("Easy"))
            return "Medium";
        if(current.equals("Medium"))
            return "Hard";
        return "Hard";
    }
    private String levelDown(String current){
        if(current.equals("Hard"))
            return "Medium";
        if(current.equals("Medium"))
            return "Easy";
        return "Easy";

    }
    public class TriviaGame extends JPanel implements MouseListener{
    private ArrayList<Question> list;
    private String currentLevel = "Easy"; 
    private int score = 0;

    public void Questions(){
        list = new ArrayList<>();
    }

    //easy
    list.add(new Question( "How many students are there at AHS(to the nearest hundred)?" , "Easy" , "1200"));
    list.add(new Ouestion( "How many High Schools are located on Albany High campus?" , "Easy" , "2"));
    list.add(new Question( "Which current class (graduation year) at AHS has the most students? " , "Easy", "2029" ));
    list.add(new Question( "Which teacher went to Brown?"), "Easy" , "Mr Neilson");
    list.add(new Question( "Who is our superintendent?", "Easy", "Sarah Stone"));
    list.add(new Question( "What time does someone with a full schedule get out on friday?", "Easy", "3:05"));
    list.add(new Question( "How many days of winter break do we have (including weekends?", "Easy", "15"));
    list.add(new Question( "How many offenses can you commit before your phone is take for three days?", "Easy", "3"));
    list.add(new Question( "How many different prepatory drills do we do(ex. fire drill)?", "Easy", "3"));
    list.add(new Question( "How many different colors are in the AHS logo?" , "Easy" , "3"));

    //medium
    list.add(new Question( "How many student bathrooms are there at AHS?", "Medium", "10"));
    list.add(new Question( "How many girls sports teams are there at AHS?", "Medium", "12"));
    list.add(new Question( "When was AHS founded?", "Medium", "1934"));
    list.add(new Question( "What time does fourth period start on monday?", "Medium", "11:25"));
    list.add(new Question( "Who is the commissioner of Outreach and Elections?", "Medium", "Cassidy S"));
    list.add(new Question( "What room number is CSA?", "Medium", "310"));
    list.add(new Question( "How many fridays in this school year do we get off?", "Medium", "8"));
    list.add(new Question( "How many students are named Sophia?", "Medium", "9"));
    list.add(new Question( "How many breaks (including lunch) do we have in a normal 5-day week?", "Medium", "11"));
    list.add(new Question( "How many passing periods do we have in a normal 5-day week?", "Medium", "18"));


    //hard
    list.add(new Question( "Who has taught at AHS the longest?","Hard","Mr Rasband"));
    list.add(new Question( "What day is the CSA AP exam(wrie as (month date)?","Hard", "may 12"));
    list.add(new Question( "How many art/visual media classes are there?","Hard","22"));
    list.add(new Question( "What percent of Albany High is Asian?","Hard","27%"));
    list.add(new Question( "What is Albany High's graduation rate?","Hard","95%"));
    list.add(new Question( "What is the official school phone number? (write as (###)-###-####)","Hard","(510)-558-2500"));
    list.add(new Question( "How many gallons can the outdoor pool hold? (round to the nearest thosand)","Hard","370,000"));
    list.add(new Question( "How many differnet types of chairs are at AHS?","Hard","14"));
    list.add(new Question( "Who is the secretay of Sisyphus Philosophy Club?","Hard","Michael L"));




public void MouseReleased(MouseEvent event){

}
public void MouseClicked(MouseEvent event){

}
public void MouseExcited(MouseEvent event){

}
public void MousePressed(MouseEvent event){

}
public void MouseEntered(MouseEvent event){

}




}











}


