import java.util.Scanner;

public class TicTacToeFancy {

    // 3x3 game board
    static char[][] board = new char[3][3];

    // ANSI color codes for better visuals
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    public static final String GREEN = "\u001B[32m";
    public static final String BOLD = "\u001B[1m";

    /**
     * Initializes the board with empty spaces.
     */
    public static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Prints the decorative game header.
     */
    public static void printHeader() {
        System.out.println("\n" + CYAN + "╔══════════════════════════════════╗");
        System.out.println("║        🎮  TIC TAC TOE GAME       ║");
        System.out.println("╚══════════════════════════════════╝" + RESET);
    }

    /**
     * Prints the Tic Tac Toe board in a fancy grid.
     */
    public static void printBoard() {
        System.out.println();
        System.out.println("    0   1   2 ");
        System.out.println("  ╔═══╦═══╦═══╗");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ║ ");
            for (int j = 0; j < 3; j++) {
                char c = board[i][j];
                // Display 'X' in red, 'O' in blue
                if (c == 'X') System.out.print(RED + "X" + RESET);
                else if (c == 'O') System.out.print(BLUE + "O" + RESET);
                else System.out.print(" ");
                System.out.print(" ║ ");
            }
            System.out.println();
            if (i < 2)
                System.out.println("  ╠═══╬═══╬═══╣");
        }
        System.out.println("  ╚═══╩═══╩═══╝");
        System.out.println();
    }

    /**
     * Checks if the given symbol ('X' or 'O') has won the game.
     * @param s The player's symbol.
     * @return true if the player has won, otherwise false.
     */
    public static boolean checkWinner(char s) {
        for (int i = 0; i < 3; i++) {
            // Check rows and columns
            if (board[i][0] == s && board[i][1] == s && board[i][2] == s) return true;
            if (board[0][i] == s && board[1][i] == s && board[2][i] == s) return true;
        }
        // Check diagonals
        if (board[0][0] == s && board[1][1] == s && board[2][2] == s) return true;
        if (board[0][2] == s && board[1][1] == s && board[2][0] == s) return true;
        return false;
    }

    /**
     * Checks if the board is completely filled (draw condition).
     * @return true if the board has no empty cells.
     */
    public static boolean isFull() {
        for (char[] row : board)
            for (char c : row)
                if (c == ' ') return false;
        return true;
    }

    /**
     * Main game loop: handles input, alternates turns, and checks game status.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        printHeader();

        // Display basic game instructions
        System.out.println(YELLOW + "📘 Instructions:");
        System.out.println("- The board uses a 3x3 grid with rows and columns numbered 0 to 2.");
        System.out.println("- Player 1 uses " + RED + "X" + RESET + ", Player 2 uses " + BLUE + "O" + RESET + ".");
        System.out.println("- On your turn, enter row and column (e.g., '1 2') to place your symbol.");
        System.out.println("- First to get 3 in a row (horizontally, vertically, or diagonally) wins!\n" + RESET);

        // Player name input
        System.out.print(YELLOW + "Enter name for Player 1 (X): " + RESET);
        String p1 = sc.nextLine();
        System.out.print(YELLOW + "Enter name for Player 2 (O): " + RESET);
        String p2 = sc.nextLine();

        boolean playAgain;
        do {
            initializeBoard();
            boolean p1Turn = true;
            boolean gameOver = false;

            printHeader();
            printBoard();

            // Game continues until a win or draw
            while (!gameOver) {
                String currentPlayer = p1Turn ? p1 : p2;
                char symbol = p1Turn ? 'X' : 'O';
                System.out.println(GREEN + currentPlayer + "'s turn (" + symbol + ")" + RESET);

                int row, col;
                // Validate player input
                while (true) {
                    System.out.print("Enter row and column (0-2): ");
                    if (!sc.hasNextInt()) {
                        System.out.println(RED + "⚠️ Invalid input! Please enter numbers only." + RESET);
                        sc.next(); // discard invalid input
                        continue;
                    }
                    row = sc.nextInt();
                    if (!sc.hasNextInt()) {
                        System.out.println(RED + "⚠️ Invalid input! Please enter numbers only." + RESET);
                        sc.next(); // discard invalid input
                        continue;
                    }
                    col = sc.nextInt();

                    // Check bounds
                    if (row >= 0 && row < 3 && col >= 0 && col < 3) {
                        if (board[row][col] == ' ') {
                            board[row][col] = symbol;
                            break;
                        } else {
                            System.out.println(RED + "⚠️ Cell already occupied! Try again." + RESET);
                        }
                    } else {
                        System.out.println(RED + "⚠️ Invalid position! Enter between 0 and 2." + RESET);
                    }
                }

                // Display updated board
                printBoard();

                // Check for winner or draw
                if (checkWinner(symbol)) {
                    System.out.println(YELLOW + "🏁 " + currentPlayer + " wins the game! 🎉" + RESET);
                    gameOver = true;
                } else if (isFull()) {
                    System.out.println(CYAN + "🤝 It's a draw!" + RESET);
                    gameOver = true;
                } else {
                    p1Turn = !p1Turn; // Switch turns
                }
            }

            // Ask if players want to play again
            System.out.print("\nPlay again? (y/n): ");
            playAgain = sc.next().equalsIgnoreCase("y");
            sc.nextLine(); // consume leftover newline
        } while (playAgain);

        // Exit message
        System.out.println("\n" + GREEN + "Thanks for playing Tic Tac Toe! 👋" + RESET);
        sc.close();
    }
}
