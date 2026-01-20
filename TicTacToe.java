

import java.util.Random;
import java.util.Scanner;

/*
 * creating the tictactoe game code 
 * based on what i learned from the java concepts
 * 
 *Here I Used: 
 *
 * -->Arrays
 * -->loops
 * -->if-else statements
 * -->Objects
 * -->Inheritance..etc
 * 
 * */
//will create a class as "TicTacToe" 
//to give board related things

class TicTacToe
{

  //i will declare a 2D board
  static char [][]board;
  //i want to  initialize the board during creation of Object 
  //so that's  why i initialize this board in constructor ,b/c this gets called  during object creation
  public TicTacToe() {
    board=new char[3][3];
    // it is a 3*3 board  and default values can be taken in the board as null character

    //at the time of creation of board only initialization has to be done
    //so call the initBoard() method here only
    initBoard();
  }

  //starting the board contains null characters but i want the empty spaces starting
  //for that i can create another method 
  //for  initializing the board to empty spaces
  void initBoard()
  {
    //i for taking rows
    //j for taking columns of length of i row
    for(int i=0;i<board.length;i++)
    {
      for(int j=0;j<board[i].length;j++)
      {
        //initialize empty character for each cell
        board[i][j]=' ';

      }
    }
  }

  // now want to display the  board
  static void dispBoard()
  {
    System.out.println("************");
    for(int i=0;i<board.length;i++)
    {
      System.out.print("|");
      for(int j=0;j<board[i].length;j++)
      {
        System.out.print(board[i][j]+" | ");

      }
      System.out.println();
      System.out.println("************");
    }
    System.out.println();
    System.out.println();

  }

  //we are placing mark at particular row ,col (and giving particular symbol )
  static void placeMark(int row,int col,char mark)
  {
    if(row >=0 && row <=2  && col>=0 && col<=2 )
    {
      board[row][col]=mark;
    }
    else
    {
      //when position is not correctly given gives invalid position
      System.out.println("Invalid Position.");
    }
  }

  //method for checking win condition based on cols

  static boolean checkColWin()
  {
    //here j value is common thatswhy we are traversing across cols (j value)
    //here j<=2 because 0-2 columns are there because 3*3 board
    for(int j=0;j<=2;j++)
    {
      // before i start i need to check it is not empty character as(board[0][j] !=' '
      if(board[0][j] != ' ' &&  board[0][j] == board[1][j] && board[1][j] == board[2][j])
      {
        return true;
      }
    }
    return false;
  }

  //method for  checking win condition based on  rows
  static boolean checkRowWin()
  {
    //here i<=2 because 0-2 rows are there because 3*3 board

    for(int i=0;i<=2;i++)
    {
      //the first character you are checking is not be empty
      if(  board[i][0] != ' '&& board[i][0] == board[i][1] && board[i][1] == board[i][2])
      {
        return true;
      }
    }
    return false;
  }

  //	//method for  checking win condition based on  diagnol
  static boolean checkDiagWin()
  {
    if(board[0][0] !=' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]  ||
        board[0][2] !=' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0])
    {
      return true;
    }
    else
    {
      return false;
    }
  }
  static  boolean checkDraw()

  {
    for(int i=0;i<=2;i++)
    {
      for(int j=0;j<=2;j++)
      {
        if(board[i][j]==' ')
        {
          return  false;
        }
      }
    }
    return true;
  }
}


//there are two players 
//i will take one as human player and another one as AI player


//human and AI players has 
//
//variables :name and  mark
//methods :makemove() and isvalidmove();



//for giving parent type reference for both players
//i will create Parent Player class
abstract class Player
{
  //the common members for both player will get from parent player
  String name;
  char mark;
  abstract void makeMove();


  //isValid method is same for both players thats why i implemented here only
  //before making a move 
    //i need to check whether it is  a valid move or not.
    //for that i will use isValidMove or not.
    boolean isValidMove(int row,int col)
    {
      //check whether move in  board  is valid or not
      if(row>=0 && row <=2 && col>=0 && col<=2)
      {
        //after it is valid check whether it is empty or not
        //for this you need to use board ,but board is somewhere 
        //for using board without creating object ,just make it as static and use with class name
        if(TicTacToe.board[row][col]==' ')
        {
          return true;
        }	
      }
      return false;
    }


}







//create a class for human player

class HumanPlayer extends Player
{

  HumanPlayer(String name,char mark)
  {

    this.name=name;      //this will eliminates
    this.mark=mark;      //the shadowing problem     
  }

  //for making a move use makeMove() method

  void makeMove()
  {
    //for making move we need to get row and col from keyboard
    Scanner scan=new  Scanner(System.in);
    //if user enters invalid move i need to give another chance
    //i need to call make move as long as user make makes invalid move 
    //if we makes correct move i will stop if
    int row,col;
    //declared outside because row and col accessible in entire loop stmt
    do
    {
      System.out.println("Enter the row and col: ");
       row=scan.nextInt();
       col=scan.nextInt();
    }while(!isValidMove(row,col));

    //it came out means it is a valid move
    //then place there
    //for placing the mark there is a method as placeMark() in Tictactoe
    //make static and use by class name
    TicTacToe.placeMark(row, col, mark);

  }


}





class AIPlayer extends Player
{

  AIPlayer(String name,char mark)
  {

    this.name=name;      //this will eliminates
    this.mark=mark;      //the shadowing problem     
  }

  //for making a move use makeMove() method

  void makeMove()
  {
    //for making move we need to get row and col from keyboard
    Scanner scan=new  Scanner(System.in);
    //if user enters invalid move i need to give another chance
    //i need to call make move as long as user make makes invalid move 
    //if we makes correct move i will stop if
    int row,col;
    //declared outside because row and col accessible in entire loop stmt
    do
    {
      System.out.println("Enter the row and col: ");
      Random r=new Random();
      row=r.nextInt(3);        //why i given 3 here is ,3 is exclusive 
      col=r.nextInt(3);           //and goes upto 3 rows(0 1 2) and  columns(0 1 2).
    }while(!isValidMove(row,col));

    //it came out means it is a valid move
    //then place there
    //for placing the mark there is a method as placeMark() in Tictactoe
    //make static and use by class name
    TicTacToe.placeMark(row, col, mark);

  }


}
















public class LaunchGame{

  public static void main(String[] args) {
    TicTacToe t=new TicTacToe();
    System.out.println("enter your name ,Opposite person is AI :");
    Scanner scan=new Scanner(System.in);
    String str=scan.nextLine();
    HumanPlayer p1= new HumanPlayer(str,'X');
    AIPlayer p2  =new AIPlayer("AI",'O');

    // i need to say who will play move first
    //for that i create currentplayer reference
  //  HumanPlayer cp;
    Player cp;
    cp=p1;

    //i need to give chance as long any one wins or draw;
    //for that i use while loop 
    TicTacToe.dispBoard();
    while(true)
    {

      //giving the chance to p1 to make move
      //for getting name use cp reference of HumanPlayer and get name
      System.out.println(cp.name+" turn:  ");
      cp.makeMove();
      //every time player makes a move we need to display the board.
      TicTacToe.dispBoard();
      //after every move check for win condition
      //for checking win condition call checkColWin(),checkRowWin(),checkDiagWin()
      //make these methods to use directly by using classname
      if(TicTacToe.checkColWin() ||TicTacToe.checkRowWin() || TicTacToe.checkDiagWin() )
      {
        //if any of this method is correct that means
        //currentPlayer (cp) is won
        System.out.println(cp.name+" is won");
        //if any one won i need to come out by breaking
        break;

      }

      // if no player won check for Draw condition
      // check before changing the player
      else if(TicTacToe.checkDraw()){
        System.out.println(" ** Game is a Draw **");
        break;
      }
      else
      {
        // else means cp is not won 
        //and current player has to change from (p1 to p2) or (p2 to p1)
        if(cp==p1)
        {
          cp=p2;
        }
        else
        {
          cp=p1;
        }

      }

    }
  }

}
