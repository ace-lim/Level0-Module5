package _01_algorithms._1_prime_or_not;

import javax.swing.JOptionPane;

public class prime {
	public static void main(String[] args) {

		
		String number = JOptionPane.showInputDialog("any number");
		int numberico = Integer.parseInt(number);
		int num = numberico / 2 +1;
		for (int x = 2; x < num; x++) {
			
			if (numberico % x == 0) {
				System.out.println("Your number is not prime");
				System.exit(0);
			} 

		}
		
		System.out.println("the number do be prime");

	}

}
