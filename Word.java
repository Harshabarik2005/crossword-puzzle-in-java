public class Word {
    String word;
    String hint;
    int row, col;
    boolean isAcross;

    public Word(String word, String hint, int row, int col, boolean isAcross) {
        this.word = word;
        this.hint = hint;
        this.row = row;
        this.col = col;
        this.isAcross = isAcross;
    }
}