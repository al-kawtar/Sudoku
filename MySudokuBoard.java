// Jesus Tejeda
// CS 143
// HW Title and Core Topics: HW #2: Sudoku #2 (isValid, isSolved)
//
// Creates new class for Sudoku. Includes a constructor, toString method, isSolved method, and isValid method
//
// pre: and post: comments before each method in your class


import java.util.*;
import java.io.*;

public class MySudokuBoard{

private final int SIZE = 9;
private char[][] Board = new char[9][9];
private Set<Character> VALID_DATA = new HashSet<>(Set.of('1','2','3','4','5','6','7','8','9'));


/*pre: file must exist in same folder as SudokuBoard 
must contain 9 characters with no spaces, and 9 rows.*/

/*post: Creates board from file, turns periods into zeroes, 
adds each char from each line to class field */
public MySudokuBoard(String file) throws FileNotFoundException{
   Scanner scan=new Scanner(new File(file) );
   try{
      for(int row=0;row<SIZE;row++){
         String line = scan.nextLine();
         for(int col=0;col<SIZE;col++){
            if(line.charAt(col)=='.')
               {Board[row][col]='0';}
            else
               {Board[row][col]=line.charAt(col);}
         }
      }
   }catch(Exception e){
      System.out.println("Something went wrong :(");
      e.printStackTrace();
      
   }
   scan.close();
}

//pre:none
//post: returns string of Sudoku Board.
public String toString(){
   String output ="";
   for(int i=0;i<SIZE;i++){
      for(int j=0;j<SIZE;j++){
         output+="["+Board[i][j]+"]";
      }
      output+= "\n";

   }
   
   return output;
}

//pre: none
//post: Checks if sudoku file is valid
public boolean isValid(){
   return validData() && validRow() && validColumn() && noDupVal();
}

//pre: none
//post: returns false if data doesn't match a value from VALID_DATA or is not zero
private boolean validData(){
   for(int i=0;i<SIZE;i++){
      for(int j=0;j<SIZE;j++){     
         char value= Board[i][j];
         if( value!='0' && !VALID_DATA.contains(value) ) {
            return false;
         }       
      }
   }
   return true;
}

//pre: none
//post: compares size of list and set of a row to check validity
private boolean validRow(){
   for(int i=0;i<SIZE;i++){
      Set<Character> setList= new HashSet<>();
      ArrayList<Character> normList=new ArrayList<>();
      for(int j=0;j<SIZE;j++){
         if(VALID_DATA.contains(Board[i][j]) ){
            setList.add(Board[i][j]);
            normList.add(Board[i][j]);
         }
      }
      if(setList.size() != normList.size()){ return false;}
   }
   return true;
}


//pre: none
//post: compares size of list and set of a column to check for validity
private boolean validColumn(){   
   for(int i=0;i<SIZE;i++){
      Set<Character> setList= new HashSet<>();
      ArrayList<Character> normList=new ArrayList<>();
      for(int j=0;j<SIZE;j++){
         if(VALID_DATA.contains(Board[j][i]) ){
            setList.add(Board[j][i]);
            normList.add(Board[j][i]);
         }
      }
      if(setList.size() != normList.size()){ return false;}
   }
   return true;
}

//pre: none
//post: returns true if none of the mini boxes contain any duplicates
private boolean noDupVal() {
    for (int spot = 1; spot <= SIZE; spot++) {
        Set<Character> setList = new HashSet<>();
        ArrayList<Character> normList = new ArrayList<>();
        int rowBegin = (spot - 1) / 3 * 3;
        int colBegin = (spot - 1) % 3 * 3;

        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                char value = Board[rowBegin + x][colBegin + y];
                if (VALID_DATA.contains(value) ) {
                    setList.add(value);
                    normList.add(value);
                }
            }
        }
        if (setList.size() != normList.size()) {
            return false;
        }
    }
    return true;
}

//pre:none
// post: returns true if the board is filled with valid char (1-9) and shows up 9 times.
public boolean isSolved(){
   Map<Character, Integer> solved =new HashMap<>();
   for(int i=0;i<SIZE;i++){
      for(int j=0;j<SIZE;j++){
         char myKey = Board[i][j];
         if(myKey == '0'){
            return false;
         } 
         solved.put(myKey, solved.getOrDefault(myKey,0)+1);
      }
  };
   for(int i=1;i<=9;i++){
      char key = (char) (i + '0');
      if(solved.getOrDefault(key,0) != 9 ){return false;}
  }
  return true;
}

}