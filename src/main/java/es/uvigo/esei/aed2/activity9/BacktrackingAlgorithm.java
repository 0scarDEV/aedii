package es.uvigo.esei.aed2.activity9;

/*-
 * #%L
 * AEDII - Activities
 * %%
 * Copyright (C) 2025 Rosalía Laza Fidalgo, María Reyes Pavón Rial,
 * Florentino Fernández Riverola, María Novo Lourés, and Miguel Reboiro Jato
 * %%
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 * #L%
 */

import es.uvigo.esei.aed2.map.Map;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class BacktrackingAlgorithm {

    public static final int SUDOKU_DIMENSION = 9;
    public static final int PUZZLE_DIMENSION = 4; // Puzzle cuadrado

    // Exercise 1
    public static boolean giveChange(int amountReturned, Map<Integer, Integer> changeAvailable, Map<Integer, Integer> solution) {
        if (changeAvailable.getKeys().isEmpty()) return false;
        Iterator<Integer> itKeys = changeAvailable.getKeys().iterator();
        boolean objetivoAlcanzado = false;

        while (itKeys.hasNext() && !objetivoAlcanzado) {
            int vBillete = itKeys.next();
            //      Si no hay billetes o el billete es mayor que la cantidad a devolver
            if (changeAvailable.get(vBillete) != 0 && vBillete <= amountReturned) {
                // Añadimos esta opción a la solución
                if (solution.get(vBillete) == null) {
                    solution.add(vBillete, 0);
                }
                solution.add(vBillete, solution.get(vBillete) + 1);
                // Actualizamos, ya cogimos un billete de este valor
                changeAvailable.add(vBillete, changeAvailable.get(vBillete) - 1);
                // Reducimos el amountReturned
                amountReturned -= vBillete;

                // Comprobamos si hemos alcanzado el objetivo
                if (amountReturned == 0) objetivoAlcanzado = true;
                else {
                    objetivoAlcanzado = giveChange(amountReturned, changeAvailable, solution);
                    if (!objetivoAlcanzado) {
                        // Deshacemos los cambios
                        solution.add(vBillete, solution.get(vBillete) - 1);
                        changeAvailable.add(vBillete, changeAvailable.get(vBillete) + 1);
                        amountReturned += vBillete;
                    }
                }
            }
        }

        return objetivoAlcanzado;
    }

    // Exercise 2
    public static boolean fillUpFlashDrive(int capacityCD, Map<String, Integer> espacePrograms, Set<String> flashDrive) {
        boolean objetivoAlcanzado = false;
        Iterator<String> iterator = espacePrograms.getKeys().iterator();

        while (iterator.hasNext() && !objetivoAlcanzado) {
            String program = iterator.next();
            int sizeProgram = espacePrograms.get(program);
            if (sizeProgram <= capacityCD) {
                // Añadimos el programa a la solución
                flashDrive.add(program);
                // Eliminamos el programa del mapa
                espacePrograms.remove(program);
                // Actualizamos el espacio disponible
                capacityCD -= sizeProgram;

                // Comprobamos si hemos alcanzado el objetivo
                if (capacityCD == 0) objetivoAlcanzado = true;
                else {
                    objetivoAlcanzado = fillUpFlashDrive(capacityCD, espacePrograms, flashDrive);
                    if (!objetivoAlcanzado) {
                        // Deshacemos los cambios
                        flashDrive.remove(program);
                        espacePrograms.add(program, sizeProgram);
                        capacityCD += sizeProgram;
                    }
                }
            }
        }

        return objetivoAlcanzado;
    }

    // Exercise 3
    public static boolean subgroups(int[] values, int[] solution, int result, int index) {
        boolean objetivo = false;

        while (index < values.length && !objetivo) {
            int candidato = values[index];
            // El candidato es válido
            if (candidato <= result) {
                // Lo marcamos como candidato válido
                solution[index] = 1;
                result -= candidato;

                if (result == 0) objetivo = true;
                else {
                    objetivo = subgroups(values, solution, result, index + 1);
                    if (!objetivo) {
                        // El candidato ya no es válido
                        solution[index] = 0;
                        result += candidato;
                    }
                }
            }
            index++;
        }

        return objetivo;
    }

    // Exercise 4
    public static boolean placeQueens(int queen, int[] board) {
        boolean objetivo = false;
        int columna = 0;

        while (columna < board.length && !objetivo) {
            if (goodPlace(queen, columna, board)) {
                board[queen] = columna;

                if (queen == board.length - 1) objetivo = true;
                else {
                    objetivo = placeQueens(queen + 1, board);
                    if (!objetivo) {
                        board[queen] = -1;
                    }
                }
            }
            columna++;
        }

        return objetivo;
    }

    private static boolean goodPlace(int queen, int column, int[] board) {
        // ¿Es amenaza colocar la reina queen en column, con las anteriores ?
        int previousQueen = 0;
        boolean isGood = true;

        while (previousQueen < queen && isGood) {
            if (board[previousQueen] == column) {
                isGood = false;
            } else if (Math.abs(previousQueen - queen) == Math.abs(board[previousQueen] - column)) {
                isGood = false;
            }
            previousQueen++;
        }

        return isGood;
    }

    // Exercise 5
    public static boolean solveSudokuMAL(int[][] board) {
        boolean objetivo = false;
        int numero = 1; // CANDIDATOS, DEL 1 AL 9

        // Recorremos el tablero buscando celdas vacías
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                // Si la celda necesita una solución (no tiene número válido asignado)
                if (board[i][j] == 0) {

                    // Esquema vuelta atrás: probamos los candidatos posibles
                    while (numero <= 9 && !objetivo) {
                        if (canInsert(board, i, j, numero)) {
                            board[i][j] = numero;
                            if (i == 8 && j == 8) objetivo = true;
                            else {
                                objetivo = solveSudokuMAL(board);
                                if (!objetivo) {
                                    board[i][j] = 0;
                                }
                            }
                        }
                        numero++;
                    }
                }
            }
        }

        return objetivo;
    }

    public static boolean solveSudoku(int[][] board) {
        // Recorremos el tablero buscando celdas vacías
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                // Si la celda necesita una solución (no tiene número válido asignado)
                if (board[i][j] == 0) {
                    /*
                     * ESQUEMA VUELTA ATRAS:
                     */
                    boolean objetivo = false;
                    // CANDIDATOS, del 1 al 9 (valores que se pueden meter en una celda del sudoku)
                    for (int num = 1; num <= 9 && !objetivo; num++) {
                        if (canInsert(board, i, j, num)) {
                            board[i][j] = num;
                            // Si estamos en la última celda, hemos terminado
                            if (i == 8 && j == 8) objetivo = true;
                            else {
                                objetivo = solveSudoku(board);
                                if (!objetivo) {
                                    board[i][j] = 0;
                                }
                            }
                        }
                    }

                    return objetivo;
                    /*
                     * FIN ESQUEMA VUELTA ATRAS
                     */
                }
            }
        }
        // Si la última celda no es cero, o el sudoku estaba ya resuelto
        return true;
    }

    private static boolean canInsert(int[][] board, int i, int j, int value) {
        // Comprueba columna
        for (int a = 0; a < SUDOKU_DIMENSION; a++) {
            if (a != i && board[a][j] == value) {
                return false;
            }
        }
        // Comprueba fila
        for (int a = 0; a < SUDOKU_DIMENSION; a++) {
            if (a != j && board[i][a] == value) {
                return false;
            }
        }
        // Comprueba cuadrado
        int y = (i / 3) * 3; // me coloco en la primera fila del cuadrado a comprobar
        int x = (j / 3) * 3; // me coloco en la primera column del cuadrado a comprobar
        for (int a = 0; a < 3; a++) { // cuadrado tiene 3 filas
            for (int b = 0; b < 3; b++) { // cuadrado tiene 3 columns
                if (a != i && b != j && board[y + a][x + b] == value) {
                    return false;
                }
            }
        }
        return true;
    }

    // Exercise 6
    public static boolean rehearseWords(char[][] maze, int positionX, int positionY, String word, int positionWord) {
        boolean objetivo = false;
        // CANDIDATO. Como solo es uno, no te hace falta el mientras.
        char letraBuscada = word.charAt(positionWord);

        // Comprobaciones de index
        int length = maze.length - 1;
        boolean posCorrecta = positionX >= 0 && positionX <= length && positionY >= 0 && positionY <= length;

        /*
         * ESQUEMA VUELTA ATRÁS SIN MIENTRAS
         */
        if (posCorrecta && letraBuscada == maze[positionX][positionY]) {
            maze[positionX][positionY] = ' '; // marco como visitada
            if (positionX == length && positionY == length) objetivo = true;
            else {
                // Comprobaciones de index
                int posNextLetra = positionWord == word.length() - 1 ? 0 : positionWord + 1;

                // ¿objetivo cumplido?
                objetivo = rehearseWords(maze, positionX + 1, positionY, word, posNextLetra)
                    || rehearseWords(maze, positionX - 1, positionY, word, posNextLetra)
                    || rehearseWords(maze, positionX, positionY + 1, word, posNextLetra)
                    || rehearseWords(maze, positionX, positionY - 1, word, posNextLetra);

                if (!objetivo) {
                    // deshacer el último paso
                    maze[positionX][positionY] = letraBuscada;
                }
            }
        }

        return objetivo;
    }

    // Exercise 7
    public static boolean solvePuzzle(PuzzleCard[][] board, List<PuzzleCard> cards) {

        return true;
    }

    // Una vez que elimina una ficha del tablero, deja la ficha y el tablero en la situación anterior a colocarla
    private static void changeSidesPuzzleCards(PuzzleCard[][] board) {
        PuzzleCard[][] board2 = new PuzzleCard[board.length][board.length];

        for (int i = 0; i < PUZZLE_DIMENSION; i++) {
            for (int j = 0; j < PUZZLE_DIMENSION; j++) {
                PuzzleCard k = board[i][j];
                if (k != null) {
                    k.setAvailableSides(k.getNumPuzzleCard());
                    if (
                        canInsertCorner(board2, i, j, k) || canInsertEdge(board2, i, j, k)
                            || isPossibleInsertCentre(board2, i, j, k)
                    ) {
                        board2[i][j] = k;
                    }
                }
            }
        }

        board = board2;

    }

    /*
     * Comprueba si es posible colocar la ficha en una de las esquinas del tablero. Para que devuelva true la ficha debe
     * contener la subcadena “00”, las posiciones i-j deben ser esquina, y la ficha encaja con las fichas con las que
     * linda que ya están colocadas en eltablero. En otro caso devolverá falso.
     */
    private static boolean canInsertCorner(PuzzleCard[][] board, int i, int j, PuzzleCard value1) {
        if (value1.getNumPuzzleCard().contains("00")) {
            String piece1;
            String piece2;

            String value = "";
            // rotar ficha y eliminar esquinas
            for (int p = 0; p < value1.getNumPuzzleCard().length(); p++) {
                // roto a partir de un borde trato la ficha como algo circular
                int position = (value1.getNumPuzzleCard().indexOf('0') + p) % value1.getNumPuzzleCard().length();
                if (value1.getNumPuzzleCard().charAt(position) != '0') {
                    value += value1.getNumPuzzleCard().charAt(position);
                }
            }

            if (i == 0 && j == 0) {
                value1.setAvailableSides(value);
                return true;
            } else if (i == 0 && j == PUZZLE_DIMENSION - 1) {
                boolean isPossible = false;
                piece1 = board[0][PUZZLE_DIMENSION - 2].getAvailableSides();
                if (board[0][PUZZLE_DIMENSION - 2].getAvailableSides().charAt(0) == value.charAt(value.length() - 1)) {
                    isPossible = true;
                    board[0][PUZZLE_DIMENSION - 2]
                        .setAvailableSides(board[0][PUZZLE_DIMENSION - 2].getAvailableSides().substring(1)); // quito el primer lado
                    value = value.substring(0, value.length() - 1); // quito el último lado
                }

                if (isPossible) {
                    value1.setAvailableSides(value);
                } else {
                    board[0][PUZZLE_DIMENSION - 2].setAvailableSides(piece1);
                }

                return isPossible;
            } else if (i == PUZZLE_DIMENSION - 1 && j == 0) {
                boolean isPossible = false;
                piece1 = board[PUZZLE_DIMENSION - 2][0].getAvailableSides();
                if (board[PUZZLE_DIMENSION - 2][0].getAvailableSides().charAt(0) == value.charAt(0)) {
                    // A la ficha de arriba sólo le queda un lado disponible
                    isPossible = true;
                    board[PUZZLE_DIMENSION - 2][0].setAvailableSides("");// quito el último lado
                    value = value.substring(1); // quito el primer lado
                }

                if (isPossible) {
                    value1.setAvailableSides(value);
                } else {
                    board[PUZZLE_DIMENSION - 2][0].setAvailableSides(piece1);
                }

                return isPossible;
            } else if (i == PUZZLE_DIMENSION - 1 && j == PUZZLE_DIMENSION - 1) {
                boolean isPossible = false;
                piece2 = board[PUZZLE_DIMENSION - 2][PUZZLE_DIMENSION - 1].getAvailableSides();
                if (
                    board[PUZZLE_DIMENSION - 2][PUZZLE_DIMENSION - 1].getAvailableSides().charAt(0) == value
                        .charAt(value.length() - 1)
                ) {
                    isPossible = true;
                    board[PUZZLE_DIMENSION - 2][PUZZLE_DIMENSION - 1].setAvailableSides("");// quito el último lado
                    value = value.substring(0, value.length() - 1); // quito el ultimo lado
                }

                if (isPossible) {
                    piece1 = board[PUZZLE_DIMENSION - 1][PUZZLE_DIMENSION - 2].getAvailableSides();
                    isPossible = false;
                    if (board[PUZZLE_DIMENSION - 1][PUZZLE_DIMENSION - 2].getAvailableSides().charAt(0) == value.charAt(0)) {
                        // en ambas cards me queda un lado disponible
                        isPossible = true;
                        board[PUZZLE_DIMENSION - 1][PUZZLE_DIMENSION - 2].setAvailableSides("");// quito el último lado
                        value = ""; // quito el ultimo lado
                    }

                    if (isPossible) {
                        value1.setAvailableSides(value);
                    } else {
                        board[PUZZLE_DIMENSION - 1][PUZZLE_DIMENSION - 2].setAvailableSides(piece1);
                        board[PUZZLE_DIMENSION - 2][PUZZLE_DIMENSION - 1].setAvailableSides(piece2);
                    }

                } else {
                    board[PUZZLE_DIMENSION - 2][PUZZLE_DIMENSION - 1].setAvailableSides(piece2);
                }

                return isPossible;
            }

        }

        return false;
    }

    /*
     * Comprueba si es posible colocar la ficha en uno de los bordes del tablero. Para que devuelva true la ficha debe
     * contener el carácter “0”, las posiciones i-j deben ser borde, y la ficha encaja con las fichas con las que linda
     * que ya están colocadas en el tablero. En otro caso devolverá falso.
     */
    private static boolean canInsertEdge(PuzzleCard[][] board, int i, int j, PuzzleCard puzzleCard) {
        if (puzzleCard.getNumPuzzleCard().contains("0") && !puzzleCard.getNumPuzzleCard().contains("00")) {
            String piece1;
            String piece2;

            boolean isPossible = false;
            String value = "";
            // rotar ficha y eliminar borde
            for (int p = 0; p < puzzleCard.getNumPuzzleCard().length(); p++) {
                int position = (puzzleCard.getNumPuzzleCard().indexOf('0') + p) % puzzleCard.getNumPuzzleCard().length();
                if (puzzleCard.getNumPuzzleCard().charAt(position) != '0') {
                    value += puzzleCard.getNumPuzzleCard().charAt(position);
                }
            }

            if (i == 0 && j > 0 && j < PUZZLE_DIMENSION - 1) { // borde de arriba
                piece1 = board[0][j - 1].getAvailableSides();
                if (board[0][j - 1].getAvailableSides().charAt(0) == value.charAt(value.length() - 1)) {
                    isPossible = true;
                    board[0][j - 1].setAvailableSides(board[0][j - 1].getAvailableSides().substring(1));// quito el primer lado
                    value = value.substring(0, value.length() - 1); // quito el ultimo lado
                }
                if (isPossible) {
                    puzzleCard.setAvailableSides(value);
                } else {
                    board[0][j - 1].setAvailableSides(piece1);
                }

                return isPossible;
            } else if (i == PUZZLE_DIMENSION - 1 && j > 0 && j < PUZZLE_DIMENSION - 1) { // borde de abajo
                piece2 = board[PUZZLE_DIMENSION - 2][j].getAvailableSides();
                if (board[PUZZLE_DIMENSION - 2][j].getAvailableSides().charAt(0) == value.charAt(1)) {
                    isPossible = true;
                    board[PUZZLE_DIMENSION - 2][j].setAvailableSides("");// quito el primer lado
                    value = value.charAt(0) + value.substring(2); // quito el lado del medio
                }

                if (isPossible) {
                    isPossible = false;
                    piece1 = board[PUZZLE_DIMENSION - 1][j - 1].getAvailableSides();
                    if (board[PUZZLE_DIMENSION - 1][j - 1].getAvailableSides().charAt(0) == value.charAt(0)) {
                        // En la ficha anterior sólo le queda un lado

                        isPossible = true;
                        board[PUZZLE_DIMENSION - 1][j - 1].setAvailableSides("");// quito el lado
                        value = value.substring(1); // quito el primer lado
                    }

                    if (isPossible) {
                        puzzleCard.setAvailableSides(value);
                    } else {
                        board[PUZZLE_DIMENSION - 1][j - 1].setAvailableSides(piece1);
                        board[PUZZLE_DIMENSION - 2][j].setAvailableSides(piece2);
                    }

                } else {
                    board[PUZZLE_DIMENSION - 2][j].setAvailableSides(piece2);
                }

                return isPossible;

            } else if (i > 0 && i < PUZZLE_DIMENSION - 1 && j == 0) { // borde izquierda
                piece1 = board[i - 1][j].getAvailableSides();
                if (board[i - 1][j].getAvailableSides().charAt(0) == value.charAt(0)) {
                    isPossible = true;
                    board[i - 1][j].setAvailableSides("");// quito el primer lado
                    value = value.substring(1); // quito el primer lado
                }

                if (isPossible) {
                    puzzleCard.setAvailableSides(value);
                } else {
                    board[i - 1][j].setAvailableSides(piece1);
                }

                return isPossible;
            } else if (i > 0 && i < PUZZLE_DIMENSION - 1 && j == PUZZLE_DIMENSION - 1) { // borde derecha
                piece1 = board[i - 1][j].getAvailableSides();
                if (board[i - 1][j].getAvailableSides().charAt(0) == value.charAt(value.length() - 1)) {
                    isPossible = true;
                    board[i - 1][j].setAvailableSides("");// quito el primer lado
                    value = value.substring(0, value.length() - 1); // quito el ultimo lado
                }

                if (isPossible) {
                    piece2 = board[i][j - 1].getAvailableSides();
                    isPossible = false;
                    if (board[i][j - 1].getAvailableSides().charAt(0) == value.charAt(value.length() - 1)) {
                        isPossible = true;
                        board[i][j - 1].setAvailableSides(board[i][j - 1].getAvailableSides().substring(1));// quito el primer lado
                        value = value.substring(0, value.length() - 1); // quito el ultimo lado
                    }

                    if (isPossible) {
                        puzzleCard.setAvailableSides(value);
                    } else {
                        board[i - 1][j].setAvailableSides(piece1);
                        board[i][j - 1].setAvailableSides(piece2);
                    }

                } else {
                    board[i - 1][j].setAvailableSides(piece1);
                }

                return isPossible;
            }
        }
        return false;
    }

    /*
     * Comprueba si es posible colocar la ficha en el centro del tablero. Para que devuelva true la ficha no puede
     * contener un carácter “0”, las posiciones i-j deben ser centro, y la ficha encaja con las fichas con las que linda
     * que ya están colocadas en el tablero. En otro caso devolverá falso.
     */
    private static boolean isPossibleInsertCentre(PuzzleCard[][] board, int i, int j, PuzzleCard puzzleCard) {
        if (!puzzleCard.getNumPuzzleCard().contains("0")) {
            String value = puzzleCard.getNumPuzzleCard();
            if (i != 0 && j != 0 && i != PUZZLE_DIMENSION - 1 && j != PUZZLE_DIMENSION - 1) {
                String piece1;
                String piece2;
                boolean isPossible = false;
                piece1 = board[i - 1][j].getAvailableSides();

                for (int p = 0; p < value.length() && !isPossible; p++) {
                    if (board[i - 1][j].getAvailableSides().charAt(0) == value.charAt(p)) {
                        isPossible = true;
                        board[i - 1][j].setAvailableSides("");
                        // girar la ficha correctamente y eliminar usada
                        String aux = "";
                        for (int x = 0; x < value.length(); x++) {
                            int pos = (p + x) % value.length();
                            if (pos != p) {
                                aux += value.charAt(pos);
                            }
                        }
                        value = aux;
                    }
                }

                if (isPossible) {
                    piece2 = board[i][j - 1].getAvailableSides();
                    isPossible = false;
                    if (board[i][j - 1].getAvailableSides().charAt(0) == value.charAt(value.length() - 1)) {
                        isPossible = true;
                        board[i][j - 1].setAvailableSides(board[i][j - 1].getAvailableSides().substring(1));// quito el primer lado
                        value = value.substring(0, value.length() - 1); // quito el ultimo lado
                    }

                    if (isPossible) {
                        puzzleCard.setAvailableSides(value);
                    } else {
                        board[i - 1][j].setAvailableSides(piece1);
                        board[i][j - 1].setAvailableSides(piece2);
                    }
                } else {
                    board[i - 1][j].setAvailableSides(piece1);
                }

                return isPossible;
            }
        }

        return false;
    }

    // Exercise 8
    public static boolean exitMaze(char[][] maze, int positionX, int positionY) {
        boolean objetivo = false;
        int length = maze.length - 1;
        boolean posCorrecta = positionX >= 0 && positionX <= length && positionY >= 0 && positionY <= length;

        // Compruebo si puedo utilizar el candidato
        // Estoy en los límites y en una posición válida (celda vacía)
        if (!posCorrecta) return false;
        char celda = maze[positionX][positionY];
        // Si es una celda accesible
        if (celda == ' ' || celda == 'T') {
            // Si necesito teletransportarme
            if (celda == 'T') {
                maze[positionX][positionY] = 'C'; // marco como visitada
                boolean teletransportado = false;
                for (int i = 0; i < maze.length - 1 && !teletransportado; i++) {
                    for (int j = 0; j < maze.length - 1 && !teletransportado; j++) {
                        if (maze[i][j] == 'T') {
                            positionX = i;
                            positionY = j;
                            teletransportado = true;
                        }
                    }
                }
            }

            // Continúo esquema vuelta atrás
            maze[positionX][positionY] = 'C'; // marco como visitada
            if (positionX == length && positionY == length) objetivo = true;
            else {
                // ¿objetivo cumplido?
                objetivo = exitMaze(maze, positionX, positionY + 1) // ABAJO
                    || exitMaze(maze, positionX + 1, positionY) // DERECHA
                    || exitMaze(maze, positionX, positionY - 1) // ARRIBA
                    || exitMaze(maze, positionX - 1, positionY); // IZQUIERDA
                if (!objetivo) {
                    // deshacer el último paso
                    maze[positionX][positionY] = 'I';
                }
            }
        }

        return objetivo;
    }

}
