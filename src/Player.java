class Player {
    private final String name;
    private final GridLayout piece;

    public Player(String name, GridLayout piece) {
        this.name = name;
        this.piece = piece;
    }

    public String getName() {
        return this.name;
    }

    public GridLayout getPieceColor() {
        return this.piece;
    }
}