// Jesus Tejeda
// CS 143
// HW Title and Core Topics: HW #1: Sudoku #1 (Board Setup), Data Structures With Java
//
// Creates new class for Sudoku. Includes a constructor and toString method.
//
// pre: and post: comments before each method in your class

import java.util.*;
import java.io.*;

public class SudokuBoard{

private List<List<String>> Board = new ArrayList<>();


/*pre: file must exist in same folder as SudokuBoard 
must contain 9 characters, which are digits 1-9 or a period.*/

/*post: Creates board from file, turns periods into spaces, 
turns each character into an array, adds it to class field */
public SudokuBoard(String file) throws FileNotFoundException{
   Scanner scan=new Scanner(new File(file) );
   while(scan.hasNextLine() ){
      List<String> sdkList =new ArrayList<>();
      String line= scan.next();
      for(int i=0;i<9;i++){
         if(line.substring(i, i+1).equals(".") ){sdkList.add(" ");}
         else{sdkList.add( line.substring(i, i+1)) ;}
      }
      if(sdkList.size() ==9){
         Board.add(sdkList);
      }
   }
   scan.close();
}


//pre:none
//post: returns string of Sudoku Board.
public String toString(){
   String output ="";
   for(List<String> A: Board){
      for(String B: A){
         output+="["+B+"]";
      }
      output+= "\n";

   }
   return output;
}
}