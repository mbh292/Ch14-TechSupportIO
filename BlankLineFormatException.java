public class BlankLineFormatException extends Exception {
    private final int lineNumber;

    public BlankLineFormatException(int lineNumber) {
        super("Two or more blank lines detected at line " + lineNumber);
        this.lineNumber = lineNumber;
    }

    public int getLineNumber() {
        return lineNumber;
    }
}