package sudoku.problemdomain;

public interface IStorage {
    void updateGameDate(Sudoku game) throws IOException;
    SudokuGame getGameData() throws IOException;
}
