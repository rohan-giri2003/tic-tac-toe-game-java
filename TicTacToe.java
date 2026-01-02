import java.util.Scanner;
public class TicTacToe
{
 private static char[][] board = new char[3][3];
 private static char currentPlayer = 'X';
 public static void main(String[] args)
{
 initializeBoard();
 displayBoard();
 while (true)
{
 playerMove();
 displayBoard();
 if (isWinner()) {
 System.out.println("Player " + currentPlayer + "
wins!");
 break;
 }
 if (isBoardFull())
{
 System.out.println("It's a draw!");
 break;
 }
 switchPlayer();
 }
 }
 // Initialize the board with empty spaces
 public static void initializeBoard() {
 for (int i = 0; i < 3; i++) {
 for (int j = 0; j < 3; j++) {
 board[i][j] = ' ';
 }
 }
 }
 // Display the current state of the board
 public static void displayBoard() {
 System.out.println("---------");
 for (int i = 0; i < 3; i++) {
 System.out.print("| ");
 for (int j = 0; j < 3; j++) {
 System.out.print(board[i][j] + " | ");
 }
 System.out.println("\n---------");
 }
 }
 // Take the current player's move
 public static void playerMove() {
 Scanner scanner = new Scanner(System.in);
 int row, col;
 while (true) {
 System.out.println("Player " + currentPlayer + ", enter
your move (row and column) (0-2): ");
 row = scanner.nextInt();
 col = scanner.nextInt();
 if (row >= 0 && row < 3 && col >= 0 && col < 3 &&
board[row][col] == ' ') {
 board[row][col] = currentPlayer;
 break;
 } else {
 System.out.println("Invalid move, try again.");
 }
 }
 }
 // Check if there's a winner
 public static boolean isWinner() {
 // Check rows and columns
 for (int i = 0; i < 3; i++) {
 if ((board[i][0] == currentPlayer && board[i][1] ==
currentPlayer && board[i][2] == currentPlayer) ||
 (board[0][i] == currentPlayer && board[1][i] ==
currentPlayer && board[2][i] == currentPlayer)) {
 return true;
 }
 }
 // Check diagonals
 if ((board[0][0] == currentPlayer && board[1][1] ==
currentPlayer && board[2][2] == currentPlayer) ||
 (board[0][2] == currentPlayer && board[1][1] ==
currentPlayer && board[2][0] == currentPlayer)) {
 return true;
 }
 return false;
 }
 // Check if the board is full
 public static boolean isBoardFull() {
 for (int i = 0; i < 3; i++) {
 for (int j = 0; j < 3; j++) {
 if (board[i][j] == ' ') {
 return false;
 }
 }
 }
 return true;
 }
 // Switch the current player
 public static void switchPlayer() {
 currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
 }
}
