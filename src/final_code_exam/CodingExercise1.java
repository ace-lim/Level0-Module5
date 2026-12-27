package final_code_exam;
import java.awt.Color;
import javax.swing.JOptionPane;
import org.jointheleague.graphical.robot.Robot;

/* Level 0 Exam: Coding  Exercise #1 */
public class CodingExercise1 {
	
    public static void main(String[] args) {
    Robot bot= new Robot();
   	 // 3. ask the user what color they would like the Robot to draw
    String color=JOptionPane.showInputDialog("what color do you want robot to draw out of red blue and green");
   	 // 4. use an if/else statement to set the pen color that the user requested (minimum of 2 colors)
    if (color.equalsIgnoreCase("red")) {
    	bot.setPenColor(255,0,0);
    }
    else if(color.equalsIgnoreCase("blue")) {
    	bot.setPenColor(0, 0, 255);
    }
    else if(color.equalsIgnoreCase("green")) {
    	bot.setPenColor(0, 255, 0);
    }
    else {
    	System.out.println("Please enter a valid color that is either red, green, or blue.");
    }
    
   	 // 2. set the pen width to 10
    bot.setPenWidth(10);
   	 // 1. make the Robot draw a shape
   	bot.penDown();
   	bot.setSpeed(100);
   	
   	for(int i=1;i<=4;i++) {
   		bot.move(100);
   		bot.turn(90);
   	}
    }

}


