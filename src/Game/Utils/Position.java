package Game.Utils;

public class Position {

    private int row;
    private int column;

    public Position(int row, int column) {
        setRow(row);
        setColumn(column);
    }

    public boolean equals(Position pos) {
        return pos.getRow() == this.getRow() && pos.getColumn() == this.getColumn();
    }

    @Override
    public String toString() {
        return "Row: " + getRow() + " Column: " + getColumn();
    }

    public int getRow() {
        return row;
    }
    public void setRow(int row) {
        this.row = row;
    }
    public int getColumn() {
        return column;
    }
    public void setColumn(int column) {
        this.column = column;
    }
}
