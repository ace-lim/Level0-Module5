package _03_method_writing._2_happy_pet;
import javax.swing.JOptionPane;

public class HappyPet {
	
	// 1. Add the following variable to the next line: static int happinessLevel = 0;
	// this will be used to store the happiness of your pet
	static int happinessLevel=0;
	public static void main(String[] args) {
		// 2. Ask the user what kind of pet they want to buy, and store their answer in a variable
			String pet=JOptionPane.showInputDialog("What kinda pet you wanna buy?");
		// 3. REPEAT steps 4 - 7 enough times to make your pet happy!
			
			while (true) {
			// 4. Use showOptionDialog to ask the user what they want to do to make their pet happy
			//    (eg: cuddle, food, water, take a walk, groom, clean up poop).
			//    Make sure to customize the title and question too.
			int task = JOptionPane.showOptionDialog(null, "what do you do for your pet", "happy test", 0, JOptionPane.INFORMATION_MESSAGE, null,
					new String[] { "bathe", "walk", "feed", "brutally attack", "starve", "love and care" }, null);
			if (happinessLevel>=3) {
				JOptionPane.showMessageDialog(null, "you love your "+pet);
				break;
			}	
			else if (task==0) {
			bath(pet);
			}
			else if (task==1) {
			walk(pet);
				}
			else if (task==2) {
			food(pet);
			}
			else if (task==3) {
			attack(pet);
			}
			else if (task==4) {
			starve(pet);
			}
			else if (task==5) {
				care(pet);
			}
			// 6. Use user input to call the appropriate method created in step 5 below.
			
			}
			// 7. If you determine the happiness level is large enough, tell the
			//    user that he loves his pet and use break; to exit for loop.
			}
	

	// 5. Create methods to handle each of your user selections.
	//    Each method should create a pop-up with the pet's response (eg. cat might purr when pet), 
	//    and INCREMENT the pet's happiness Level.
	public static void bath(String p) {
	
		JOptionPane.showMessageDialog(null, p+" is clean" );
		happinessLevel+=1;
		}
	public static void walk(String p) {
		JOptionPane.showMessageDialog(null, p+" has been walked");
		happinessLevel+=1;
		
	}
	public static void food(String p) {
		JOptionPane.showMessageDialog(null, p+" has been fed");
		happinessLevel+=1;
		}
	public static void attack(String p) {
		
		JOptionPane.showMessageDialog(null, p+" has been attacked" );
		happinessLevel-=2;
		}
	public static void starve(String p) {
		
		JOptionPane.showMessageDialog(null, p+" has been starved" );
		happinessLevel-=2;
		}
	public static void care(String p) {
		
		JOptionPane.showMessageDialog(null, p+" is cared for" );
		happinessLevel+=1;
		}
	
	}

