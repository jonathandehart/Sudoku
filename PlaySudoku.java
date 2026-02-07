// Jonathan Dehart
// CS 143
// HW #1 Sudoku #1 (board set up)
// So far, this program will create the class SudokuBoard and print an instance
// to the console.

import java.io.*;
import java.util.*;

public class PlaySudoku {

   //pre: SudokuBoard class is created and contains constructor/toString
   //post: prints game board to console
   public static void main(String[] args) {
      SudokuBoard test = new SudokuBoard("boards/grid-violation.sdk");
      System.out.println(test);
      if (test.isValid()) {
         System.out.println("True");
      }
      if (test.isSolved()) {
         System.out.println("Solved");
      }
   }

} // adding this for a new commit

/*      ----jGRASP exec: java PlaySudoku
 (2)( )( )|(1)( )(5)|( )( )(3)
 ( )(5)(4)|( )( )( )|(7)(1)( )
 ( )(1)( )|(2)( )(3)|( )(8)( )
 -----------------------------
 (6)( )(2)|(8)( )(7)|(3)( )(4)
 ( )( )( )|( )( )( )|( )( )( )
 (1)( )(5)|(3)( )(9)|(8)( )(6)
 -----------------------------
 ( )(2)( )|(7)( )(1)|( )(6)( )
 ( )(8)(1)|( )( )( )|(2)(4)( )
 (7)( )( )|(4)( )(2)|( )( )(1)
 -----------------------------
 
 
  ----jGRASP: Operation complete.
*/