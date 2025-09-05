
import java.util.Scanner;

public class GameOfLife {
    private static final int GRID_SIZE = 5;

    public static void main(String[] args) throws InterruptedException {
        // On initialisation de la grille avec 3 cellules vivantes(valeur 1)
        int[][] grid = {
                {0, 0, 0, 0, 0},
                {0, 0, 1, 0, 0},
                {0, 0, 1, 0, 0},
                {0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0},
        };

        // Demande et recuperation du nombres de generations
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrer le nombre de générations à exécuter : ");
        int numberOfGenerations = sc.nextInt();

        for (int gen = 0; gen < numberOfGenerations; gen++) {
            System.out.println("Génération " + (gen + 1) + ":");
            printGrid(grid);
            grid = nextGeneration(grid);
            Thread.sleep(1000); // Petite pause pour faire effet animation
        }
    }

    private static int[][] nextGeneration(int[][] grid) {
        int[][] nextGrid = new int[GRID_SIZE][GRID_SIZE];

        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                int neighbors = countLiveNeighbors(grid, r, c);
                if (grid[r][c] == 1 && (neighbors == 2 || neighbors == 3)) {
                    nextGrid[r][c] = 1; // survit
                } else if (grid[r][c] == 0 && neighbors == 3) {
                    nextGrid[r][c] = 1; // naissance
                } else {
                    nextGrid[r][c] = 0; // meurt/reste morte
                }
            }
        }

        return nextGrid;
    }

    private static int countLiveNeighbors(int[][] grid, int row, int column) {
        int aliveCount = 0;
        for (int deltaRow = -1; deltaRow <= 1; deltaRow++) {
            for (int deltaCol = -1; deltaCol <= 1; deltaCol++) {
                if (deltaRow == 0 && deltaCol == 0) continue; // ignore la cellule elle-même
                int neighborRow = row + deltaRow;
                int neighborCol = column + deltaCol;
                if (neighborRow >= 0 && neighborRow < GRID_SIZE && neighborCol >= 0 && neighborCol < GRID_SIZE) {
                    aliveCount += grid[neighborRow][neighborCol];
                }
            }
        }
        return aliveCount;
    }

    private static void printGrid(int[][] grid) {
        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                System.out.print(grid[r][c] == 1 ? "█ " : ". ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
