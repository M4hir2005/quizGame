package quizGame;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		//array of questions
		//2d array for answers
		
		//title welcome
		//ask a question
		//have a set of answers
		//confirm whether the answer is right or wrong
		//after 5 questions add up the total they got right
		
		Scanner scanner = new Scanner(System.in);
		int userInput;
		int score = 0;
		
		String[] questions = {"Question-1) What is the third planet from the sun?",
							  "Question-2) What is the name for a circumference of a circle?",
							  "Question-3) What is the name of a shape with two parallel sides",
							  "Question-4) What is another name for 100 years",
							  "Question-5) What is a naming word called in grammar"
							 };
		
		String[][] options = {
				  			  {"1. Jupiter", "2. Uranus", "3. Saturn", "4. Earth"},
				  			  {"1. Pie", "2. Cupcake", "3. Perimeter", "4. PI"},
				  			  {"1. Parallelogram", "2. Diamond", "3. Circle", "4. Triangle"},
				  			  {"1. Millenium", "2. Decade", "3. Century", "4. there is no name"},
				  			  {"1. Verb", "2. Noun", "3. Adjective", "4. Adverb"}
				  			  };
		
		int[] answers = {4, 4, 1, 3, 2};
		
		welcomeMessage();
		for(int i = 0; i < questions.length; i++) {
			System.out.println(questions[i]);
			for(String option: options[i]) {
				System.out.println(option);
					}
			System.out.println("Please select an answer:");
			userInput = scanner.nextInt();
			if(userInput == answers[i]) {
				System.out.println("*******");
				System.out.println("correct");
				System.out.println("*******");
				score++;
			} else {
				System.out.println("*********");
				System.out.println("incorrect");
				System.out.println("*********");
			}

				}
		System.out.println("You got " + score + " out of 5");

		scanner.close();
			}
		


	static void welcomeMessage() {
		String welcomeMSG = "Hello and welcome to my quiz program";
		for(int i = 0; i < welcomeMSG.length(); i++) {
			System.out.print("*");			
		}
		System.out.println();
		System.out.println(welcomeMSG);
		for(int i = 0; i < welcomeMSG.length(); i++) {
			System.out.print("*");			
		}
		System.out.println();
	}
	

}
//for(int i = 0; i < questions.length; i++) {
//	System.out.println(questions[i]);
//	for(String[] option: options) {
//		for(String selection: option) {
//			System.out.println(selection);
//				}
//			}
//		}
// This is what we used to have when we made our array to loop through questions. This gets really complicated and hard to think about and we did it because we didn't know we could use indexs for, for each loops.
