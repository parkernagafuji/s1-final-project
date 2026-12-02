import java.x.swing;
import java.awt.Event;
import java.util.ArrayList;
import java.until.Scanner; 

public class TriviaGame extends JPanel implements{
    private ArrayList<Question>list;
    private String currentDifficulty = "Easy"; 
    private int score = 0;

public TriviaGame(){
    
    JFrame myFrame = new JFrame();
    myFrame.setTitle("Parker and Abi's Trivia Game");
    myFrame.setSize(300, 300);
    myFrame.add(this);
    myFrame.loadQuestions();
    myFrame.setVisible(true);
    
    list.add(new Question( " How many students are there at AHS? "));
    list.add(new Ouestion( " How many High Schools are located on Albany High campus?"));
    list.add(new Question( " Which current class (graduation year) at AHS has the most students? " ));
    list.add(new Question( " Which teacher went to Brown?"));
    list.add(new Question("Who is our superintendent?"));
    list.add(new Question("What time does someone with a full schedule get out on friday?"));
    list.add(new Question(" How many days of winter break do we have (including weekends?"));
    list.add(new Question("How many offenses can you commit before your phone is take for three days?"));
    list.add(new Question(" How many different prepatory drills do we do(ex. fire drill)?"));




}











}


