// Jonathan Dehart
// CS 143
// HW #1 Sudoku #1 (board set up)
// So far, this program will create the class SudokuBoard which creats a board as an array, tests to see if 
// the board is valid, and tests to see if the board has been solved.

import java.io.*;
import java.util.*;


public class SudokuBoard {

   private char[][] board;
   private Set<Character> dataSet;
   private boolean isBoardValid;

   public SudokuBoard (String fileName)  {
      this.board = new char[9][9];
      this.dataSet = new HashSet<Character>(readFile(fileName));
      this.isBoardValid = isValid();
      readFile(fileName);
   }
   
   
   //pre: field board[][] has been declared
   //post: board[][] should be 9x9 array filled with data from the file passed in the argument and will return a set with the board data
   public Set<Character> readFile(String fileName) {
      Set<Character> dataSet = new HashSet<Character>();
      try {
         Scanner file = new Scanner(new File(fileName));
         String data = "";
         while (file.hasNextLine()) {
            data += file.nextLine();
         }
      
         int index = 0;
         for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
               if (data.charAt(index) == '.') {
                  board[i][j] = ' ';
                  dataSet.add(board[i][j]);
                  
                  
            } else {
               board[i][j] = data.charAt(index);
               dataSet.add(board[i][j]);
               
            }
            index++;
            }
         }
      } catch (FileNotFoundException e) {
         System.out.println("Dear user, there was no file found in the location you specified");
      }
      return dataSet;
   }
   
   
   //pre: the methods data(), row(), column(), and miniSquareValid() all return boolean values
   //post: returns true if all 4 methods also return true
   public boolean isValid() {
      if (data() && row()
         && column() && miniSquareValid()) {
         return true;
      }
      return false;
   }
   
   
   //pre: fields board[][] and dataSet have been declared and constructed
   //post: returns true if all of this.dataSet is the char 1-9 or a char space 
   private boolean data() {

         Set<Character> chars = new HashSet<Character>();
         for (char c = '1'; c <= '9'; c++) {
            chars.add(c);
         }
         chars.add(' ');
         
         Set<Character> badData = new HashSet<Character>(this.dataSet);
         badData.removeAll(chars);
         
         if (badData.size() == 0) {
            return true;
         } 
      return false;
   }
   
   
   //pre: field board[][] has been declared and constructed
   //post: returns true each row in data has no numbers that repeat
   private boolean row() {
   
      for (int i = 0; i < this.board.length; i++) {
         Set<Character> rowSet = new HashSet<Character>();
         int setSize = 0;
         
         for (int j = 0; j < this.board[i].length; j++) {
            char currentChar = this.board[i][j];
            rowSet.add(currentChar);
            if (rowSet.size() == setSize && currentChar != ' ') {
               return false;
            } else {
               setSize = rowSet.size();
            }
         }
      }
      
      return true;
   }
   
   
   //pre: field board[][] has been declared and constructed
   //post: returns true if each column in data has no numbers that repeat  
   private boolean column() {
   
      for (int i = 0; i < this.board.length; i++) {
         Set<Character> columnSet = new HashSet<Character>();
         int setSize = 0;
         
         for (int j = 0; j < this.board[i].length; j++) {
            char currentChar = this.board[j][i];
            columnSet.add(currentChar);
            if (columnSet.size() == setSize && currentChar != ' ') {
               return false;
            } else {
               setSize = columnSet.size();
            }
         }
      }
      return true;     
   }
   
   //pre: field board[][] has been declared and constructed
   //post: returns a char[3][3] from the data
   private char[][] miniSquare(int spot) {
      char[][] mini = new char[3][3];
      for(int r = 0; r < 3; r++) {
         for(int c = 0; c < 3; c++) {
            mini[r][c] = this.board[(spot - 1) / 3 * 3 + r][(spot - 1) % 3 * 3 + c];
         }
      }
      return mini;
   }
 
 
   //pre: field board[][] has been declared and constructed, method miniSquare() returns an array char[3][3] from the data
   //post: returns true each if each mini square in data has no numbers that repeat     
   private boolean miniSquareValid() {
      for (int i = 1; i <= 9; i++) {
         char[][] square = miniSquare(i);
         Set<Character> squareSet = new HashSet<Character>();
         int setSize = 0;
         
         for (int j = 0; j < square.length; j++) {                   
            for (int k = 0; k < square[j].length; k++) {
               char currentChar = square[j][k];
               squareSet.add(currentChar);
               if (squareSet.size() == setSize && currentChar != ' ') {
                  return false;
               } else {
                  setSize = squareSet.size();
               }
            }
         }  
      }
      return true;
   }
   
   //pre: field board[][] has been declared and constructed and method isValid() returns a boolean
   //post: returns true if board is valid and has been filled out correctly with 1-9 in each row/column/mini square and no repeats
   public boolean isSolved() {
      Map<Character, Integer> solution = new HashMap<Character, Integer>();
      for (int i = 0; i < 9; i++) {
         for (int j = 0; j < 9; j++) {
            char val = board[i][j];
            if (solution.containsKey(val)) {
               int count = solution.get(val);
               solution.put(val, count + 1);
            } else {
               solution.put(val, 1);
            }
         }
      }
      Set<Character> keySet = solution.keySet();
      int count = 0;
      for (char key : keySet) {
         int times = solution.get(key);
         if (times == 9) {
            count++;
         }
      }
      if (count == 9 && this.isBoardValid) {
         return true;
      }
      
      return false;
   }
   
   
   //pre: SudokuBoard object has been created
   //post: Prints board to the console when called
   public String toString() {
      String result = "";
      for (int i = 0; i < 9; i++) {
         for (int j = 0; j < 9; j++) {
            result += "(" + board[i][j] + ")";
            if (j == 2 || j == 5) {
               result += "|";
            }
         }
         result += "\n";
         if (i == 2 || i == 5 || i == 8) {
            result += "-----------------------------\n";
         }
      }
      return result;
   }
}