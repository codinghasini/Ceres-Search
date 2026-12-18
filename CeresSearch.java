package IBHLQueues;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class CeresSearch {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter your Ceres Search Here:");
		
		ArrayList<ArrayList<String>> ceres = new ArrayList<ArrayList<String>>();
		while (input.hasNextLine()) {
		    String line = input.nextLine();
		    if (line.isEmpty()) {
		        break;
		    }
		    String[] chars = line.split("");
		    ArrayList<String> charArray = new ArrayList<>(Arrays.asList(chars));
		    ceres.add(charArray);
		}
		
		
		ArrayList<Integer> cols = new ArrayList<Integer>();
		
		for(int i = 0; i < ceres.get(0).size(); i++) {
			cols.add(i);
		}
		
		System.out.println("Ceres Is:");
		
		
		for(int i = 0; i < ceres.size(); i++) {
			if(i == 0) {
				System.out.print("   ");
				for(int col : cols) {
					System.out.print(col + "  ");
				}
				System.out.println();
			}
			System.out.println( i + " " + ceres.get(i));
		}
		
		System.out.println();
		System.out.println("Enter your Word Here: ");
		ArrayList<String> word = new ArrayList<String>();
		
		while (input.hasNextLine()) {
		    String line = input.nextLine();
		    if (line.isEmpty()) {
		        break;
		    }
		    String[] chars = line.split("");
		    word = new ArrayList<String>(Arrays.asList(chars));
		}
		
		System.out.println("Word is: " + word);
		
		
		System.out.println("Your word has been found in the Ceres " + wordCount(ceres, word) + " times!");
		
	}
	
	public static int wordCount(ArrayList<ArrayList<String>> ceres, ArrayList<String> word) {
		if (ceres.isEmpty() || word.isEmpty()) {
			return 0;
		}
		
		int wordCount = 0;
		int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
		
		for (int i = 0; i < ceres.size(); i++) {
			for (int j = 0; j < ceres.get(i).size(); j++) {
				if (ceres.get(i).get(j).equals(word.get(0))) {
					for (int[] dir : directions) {
						if (wordMatches(ceres, i, j, dir, word)) {
							wordCount++;
						}
					}
				}
			}
		}
		
		return wordCount;
	}
	
	public static boolean wordMatches(ArrayList<ArrayList<String>> ceres, int i, int j, int[] dir, ArrayList<String> word) {
		int rows = ceres.size();
		int cols = ceres.get(0).size();

		//loops through every letter in the word
		for (int k = 0; k < word.size(); k++) {
			//calculates row index where the letter should be
			int nr = i + k * dir[0];

			//calculates column index where the letter should be
			int nc = j + k * dir[1];

			//checks if letter isn't in correct spot
			if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || !ceres.get(nr).get(nc).equals(word.get(k))) {
				return false;
			}
		}

		//returns true if letter is in correct spot
		return true;
	}


}
