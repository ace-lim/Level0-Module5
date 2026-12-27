/* Level 0 Exam: Coding  Exercise #2 */
import javax.swing.JOptionPane;

/**
 * Write a program that asks the user for their age. 
 * Tell them which year they were born. 
 * If they are over 30, tell them they are too old to play this game.
 **/

public class thing {
public static void main(String[] args) {


String old=JOptionPane.showInputDialog("how old are you");
int age=Integer.parseInt(old);
int year=2026-age;
if (age<=30) {
JOptionPane.showMessageDialog(null, "You were born in "+year+"!");
}
else if (age>30){
	JOptionPane.showMessageDialog(null, "unc its time to retire and stop playing this game");
}
	}
		}
	
